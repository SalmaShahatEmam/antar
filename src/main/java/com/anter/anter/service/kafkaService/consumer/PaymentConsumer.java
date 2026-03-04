package com.anter.anter.service.kafkaService.consumer;

import com.anter.anter.dto.order.orderEvent.PaymentEvent;
import com.anter.anter.model.order.Payment;
import com.anter.anter.model.order.SalesOrder;
import com.anter.anter.model.order.enums.PaymentStatus;
import com.anter.anter.jpaRepo.PaymentRepo;
import com.anter.anter.jpaRepo.SalesOrderRepo;
import jakarta.transaction.Transactional;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@Component
public class PaymentConsumer {
    private final SalesOrderRepo salesOrderRepository;
    private final PaymentRepo paymentRepository;

    public PaymentConsumer(SalesOrderRepo salesOrderRepository, PaymentRepo paymentRepository) {
        this.salesOrderRepository = salesOrderRepository;
        this.paymentRepository = paymentRepository;
    }

    @KafkaListener(topics = "${kafka.topic.payment}", groupId = "payment-group")
    @Transactional
    public void consumePaymentEvent(PaymentEvent paymentEvent) {
        try {
            SalesOrder salesOrder = salesOrderRepository.findById(paymentEvent.getOrderId())
                    .orElseThrow(() -> new RuntimeException("SalesOrder not found for ID: " + paymentEvent.getOrderId()));

            Payment payment = paymentRepository.findById(paymentEvent.getPaymentId())
                    .orElseThrow(() -> new RuntimeException("Payment not found for ID: " + paymentEvent.getPaymentId()));
            payment.setPaymentStatus(paymentEvent.getPaymentStatus());
            payment.setTransactionId(paymentEvent.getTransactionId());
            paymentRepository.save(payment);
            salesOrder.setIsPaid(paymentEvent.getPaymentStatus() == PaymentStatus.PAID || paymentEvent.getPaymentStatus() == PaymentStatus.AUTHORIZED);
            salesOrderRepository.save(salesOrder);

            System.out.println("Processed payment event for order ID: " + paymentEvent.getOrderId());
        } catch (Exception e) {
            throw e;
        }
    }
}
