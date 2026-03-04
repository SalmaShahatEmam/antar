package com.anter.anter.service.kafkaService.producers;

import com.anter.anter.dto.order.orderEvent.OrderEvent;
import com.anter.anter.dto.order.orderEvent.PaymentEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
@ConditionalOnProperty(value = "spring.kafka.enabled",
        havingValue = "false")
@Service
public class OrderProducer {
    private final KafkaTemplate<String, Object> kafka;
    @Value("${kafka.topic.order}")
    private String orderTopic;
    @Value("${kafka.topic.payment}")
    private String paymentTopic;
@Autowired
    public OrderProducer(KafkaTemplate<String, Object> kafka){
    this.kafka=kafka;
}
    public void sendOrderPlacedEvent(OrderEvent event) {
        kafka.send(orderTopic, String.valueOf(event.getOrderId()), event);
        System.out.println("Sent OrderPlacedEvent for Order ID: " + event.getOrderId() + " to Kafka topic: " + orderTopic);
    }

    public void sendPaymentEvent(PaymentEvent event) {
        kafka.send(paymentTopic, String.valueOf(event.getPaymentId()), event);
        System.out.println("Sent PaymentEvent for Payment ID: " + event.getPaymentId() + " (Order ID: " + event.getOrderId() + ") to Kafka topic: " + paymentTopic);
    }
}
