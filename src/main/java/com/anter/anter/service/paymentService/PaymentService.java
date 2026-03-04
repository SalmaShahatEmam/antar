package com.anter.anter.service.paymentService;

import com.anter.anter.dto.order.CheckoutRequestDto;
import com.anter.anter.model.order.Payment;
import com.anter.anter.model.order.SalesOrder;

import java.math.BigDecimal;

public interface PaymentService {
    public Payment processAndRecordPayment(SalesOrder
                                                   salesOrder, BigDecimal finalAmount, CheckoutRequestDto checkoutRequest);
}
