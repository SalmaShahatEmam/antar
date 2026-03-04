package com.anter.anter.service.paymentService;

import com.anter.anter.dto.order.CheckoutRequestDto;
import com.anter.anter.dto.order.orderEvent.PaymentEvent;
import com.anter.anter.model.order.Payment;
import com.anter.anter.model.order.SalesOrder;
import com.anter.anter.jpaRepo.PaymentRepo;
import com.anter.anter.service.kafkaService.producers.OrderProducer;
import com.anter.anter.service.orderService.strategy.PaymentProcessor;
import com.anter.anter.service.orderService.strategy.PaymentProcessorFactory;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false"
)
@Service
@Slf4j
public class PaymentServiceImpl implements  PaymentService{

    @Autowired
    private PaymentRepo paymentRepository;
    @Autowired
    private PaymentProcessorFactory paymentProcessorFactory;
    @Autowired
    private OrderProducer kafkaProducerService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
@Override
@Transactional
    public Payment processAndRecordPayment(SalesOrder salesOrder, BigDecimal finalAmount, CheckoutRequestDto checkoutRequest) {
    if (finalAmount == null || finalAmount.compareTo(BigDecimal.ZERO) <= 0) {
        log.info("Skipping payment processing for order ID {} as amount is {}", salesOrder.getId(), finalAmount);
        return null; // No payment processed for zero amount (e.g., backorder-only order)
    }
        PaymentProcessor paymentProcessor = paymentProcessorFactory.getPaymentProcessor(checkoutRequest.getPaymentMethod());
        Payment payment = paymentProcessor.perocessPayment(salesOrder, finalAmount, checkoutRequest);
        // Publish Payment Event
        PaymentEvent paymentEvent = new PaymentEvent(
                payment.getId(),
                salesOrder.getId(),
                salesOrder.getAccount().getAccountId(),
                salesOrder.getPaymentMethod(),
                payment.getPaymentStatus(),
                payment.getAmount(),
                payment.getTransactionId(),
                LocalDateTime.now(),
                "Payment " + payment.getPaymentStatus() + " for order " + salesOrder.getId()
        );
applicationEventPublisher.publishEvent(paymentEvent);
        return payment;
    }
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleLifeCycleEvent(PaymentEvent event) {
        System.out.println("🔥 Sending to Kafka after transaction commit...");
        try {
            kafkaProducerService.sendPaymentEvent(event);
        }catch (Exception e){
            throw  e;
        }
    }
}