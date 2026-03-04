package com.anter.anter.service.walletService;

import com.anter.anter.dto.user.messageModel.MessageModel;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.dto.user.wallet.WalletDto;
import com.anter.anter.model.users.Wallet;

import java.math.BigDecimal;

public interface WalletService {


    MessageToAll addWallet(WalletDto walletDto);
    public boolean canAutoPay(Wallet wallet, BigDecimal amount);
    public void deductAmount(Wallet wallet, BigDecimal amount);

    MessageToAll increaseAmount(WalletDto walletDto);
}
