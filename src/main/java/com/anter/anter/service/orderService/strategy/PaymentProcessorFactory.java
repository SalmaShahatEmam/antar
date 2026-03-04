package com.anter.anter.service.orderService.strategy;

import com.anter.anter.model.order.enums.PaymentMethod;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Component
public class PaymentProcessorFactory {
    private final  Map<PaymentMethod, PaymentProcessor> processorMap;

    @Autowired
    public PaymentProcessorFactory(List<PaymentProcessor> processorList) {
        this.processorMap = processorList.stream()
                .collect(Collectors.toMap(PaymentProcessor::providePaymentMethod, Function.identity()));
    }

    public PaymentProcessor getPaymentProcessor(PaymentMethod paymentMethod) {
        PaymentProcessor processor = processorMap.get(paymentMethod);
        if (processor == null) {
            throw new IllegalArgumentException("No payment processor found for method: " + paymentMethod);
        }
        return processor;
    }
}
