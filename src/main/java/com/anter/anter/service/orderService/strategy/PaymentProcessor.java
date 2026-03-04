package com.anter.anter.service.orderService.strategy;

import com.anter.anter.dto.order.CheckoutRequestDto;
import com.anter.anter.model.order.Payment;
import com.anter.anter.model.order.SalesOrder;
import com.anter.anter.model.order.enums.PaymentMethod;

import java.math.BigDecimal;

public interface PaymentProcessor {
    PaymentMethod providePaymentMethod();
    Payment perocessPayment(SalesOrder order, BigDecimal amount, CheckoutRequestDto requestDto);
}
