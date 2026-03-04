package com.anter.anter.service.walletService.impl;

import com.anter.anter.annotaion.Audited;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.dto.user.wallet.WalletDto;
import com.anter.anter.mapper.WalletMapper;
import com.anter.anter.model.users.Account;
import com.anter.anter.model.users.Wallet;
import com.anter.anter.jpaRepo.AccountRepo;
import com.anter.anter.jpaRepo.WalletRepo;
import com.anter.anter.service.walletService.WalletService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class WalletServiceImpl implements WalletService {
    private WalletRepo walletRepo;
    private AccountRepo accountRepo;
    @Autowired
   public WalletServiceImpl(WalletRepo walletRepo,AccountRepo accountRepo){

        this.walletRepo = walletRepo;
        this.accountRepo = accountRepo;
    }
    @Override
    @Audited(successActionType = "Added Credit limit",
            failedActionType = "FAILED add Credit limit",
            successGetReason = "'Added Credit limit with account id: ' + #walletDto.accountId",
            failureGetReason = "'Tried to added Credit limit: ' + #walletDto.accountId"
    )
    public MessageToAll addWallet(WalletDto walletDto) {
        try{
      Account account = accountRepo.findById(walletDto.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found"));
          Wallet wallet1 =  walletRepo.findByAccount_AccountId(account.getAccountId());
        if (wallet1!=null)throw new RuntimeException("user have wallet");
        Wallet wallet = WalletMapper.INSTANCE.mapToWallet(walletDto);
        if(wallet==null){
            throw new RuntimeException("Occurs errors");
        }
        walletRepo.save(wallet);
        return new  MessageToAll("Success Created Credit limit ",wallet, LocalDate.now());
    }catch (Exception e){
       throw new RuntimeException(e.getMessage());
        }
    }
    @Transactional
    @Override
    public void deductAmount(Wallet wallet, BigDecimal amount) {
        if (wallet == null || amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Invalid wallet or amount provided for deduction.");
        }

        // Ensure the balance is sufficient before deducting to prevent negative balance
        if (wallet.getBalance().compareTo(amount) < 0) {
            throw new IllegalStateException("Insufficient wallet balance for deduction.");
        }

        wallet.setBalance(wallet.getBalance().subtract(amount));
        walletRepo.save(wallet);
    }

    @Override
    @Transactional
    public MessageToAll increaseAmount(WalletDto walletDto) {
        Wallet wallet = walletRepo.findByAccount_AccountId(walletDto.getAccountId());
                if(wallet==null)new RuntimeException("Wallet not found for the specified account.");

        if (walletDto.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount to increase must be positive.");
        }
        wallet.setBalance(wallet.getBalance().add(walletDto.getBalance()));
        walletRepo.save(wallet);
        return new MessageToAll("Successfully increased balance.", walletDto, LocalDate.now());
    }

    @Override
public boolean canAutoPay(Wallet wallet, BigDecimal amount) {
    if (wallet == null || amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
        return false;
    }
    return wallet.getBalance().compareTo(amount) >= 0;
}
}
