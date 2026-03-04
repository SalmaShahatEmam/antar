package com.anter.anter.service.orderService.strategy;

import com.anter.anter.dto.order.CheckoutRequestDto;
import com.anter.anter.model.order.Payment;
import com.anter.anter.model.order.SalesOrder;
import com.anter.anter.model.order.enums.PaymentMethod;
import com.anter.anter.model.order.enums.PaymentStatus;
import com.anter.anter.model.users.Account;
import com.anter.anter.model.users.Terms;
import com.anter.anter.jpaRepo.AccountRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class TermPaymentProcessor implements PaymentProcessor{

    @Autowired
    private AccountRepo accountRepository;

    @Override
    public PaymentMethod providePaymentMethod() {
        return PaymentMethod.TERMS;
    }

    @Override
    public Payment perocessPayment(SalesOrder order, BigDecimal amount, CheckoutRequestDto requestDto) {
        Account account = order.getAccount();

        if (account == null) {
            throw new RuntimeException("Account not found for order: " + order.getId());
        }


        account = accountRepository.findById(account.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        Terms terms = account.getTerms();


        // Check eligibility based on the Terms entity's flags
        boolean isEligibleForTerms = false;
        if (terms.isTerm30() || terms.isTerm60()) { // You can expand this logic
            isEligibleForTerms = true;
        }


        if (!isEligibleForTerms) {
            Payment payment = new Payment();
            payment.setOrder(order);
            payment.setPaymentType(PaymentMethod.TERMS.name());
            payment.setAmount(amount);
            payment.setPaymentDate(LocalDateTime.now());
            payment.setPaymentStatus(PaymentStatus.FAILED);
            order.setIsPaid(false);
            throw new RuntimeException("Account " + account.getAccountId() + " is not eligible for the selected terms payment.");
        }


        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setPaymentType(PaymentMethod.TERMS.name());
        payment.setAmount(amount);
        payment.setPaymentDate(LocalDateTime.now());
        payment.setPaymentStatus(PaymentStatus.AUTHORIZED); // Authorized payment on terms
        payment.setTransactionId("TERMS_AGREEMENT_" + System.currentTimeMillis());
        order.setIsPaid(true);

        return payment;
    }
}