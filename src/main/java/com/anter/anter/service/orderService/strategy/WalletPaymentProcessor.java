package com.anter.anter.service.orderService.strategy;

import com.anter.anter.dto.order.CheckoutRequestDto;
import com.anter.anter.model.order.Payment;
import com.anter.anter.model.order.SalesOrder;
import com.anter.anter.model.order.enums.PaymentMethod;
import com.anter.anter.model.order.enums.PaymentStatus;
import com.anter.anter.model.users.Account;
import com.anter.anter.model.users.Wallet;
import com.anter.anter.jpaRepo.WalletRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class WalletPaymentProcessor implements PaymentProcessor{
    @Autowired
    private WalletRepo walletRepository;
    @Override
    public PaymentMethod providePaymentMethod() {
        return PaymentMethod.WALLET;
    }

    @Override
        public Payment perocessPayment(SalesOrder order, BigDecimal amount, CheckoutRequestDto requestDto) {
            Account account = order.getAccount();

            if (account == null) {
                throw new RuntimeException("Account not found for order: " + order.getId());
            }

            Wallet wallet = account.getWallet();

            if (wallet == null || wallet.getBalance().compareTo(amount) < 0) {
                Payment payment = new Payment();
                payment.setOrder(order);
                payment.setPaymentType(PaymentMethod.WALLET.name());
                payment.setAmount(amount);
                payment.setPaymentDate(LocalDateTime.now());
                payment.setPaymentStatus(PaymentStatus.FAILED);
                order.setIsPaid(false);
                throw new RuntimeException("Insufficient wallet balance or wallet not found for account: " + account.getAccountId());
            }

            wallet.setBalance(wallet.getBalance().subtract(amount));
            walletRepository.save(wallet);

            Payment payment = new Payment();
            payment.setOrder(order);
            payment.setPaymentType(PaymentMethod.WALLET.name());
            payment.setAmount(amount);
            payment.setPaymentDate(LocalDateTime.now());
            payment.setPaymentStatus(PaymentStatus.PAID);
            payment.setTransactionId("WALLET_TRANS_" + System.currentTimeMillis());
            order.setIsPaid(true);
            return payment;
        }
    }