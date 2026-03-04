package com.anter.anter.config.kafka;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.TopicPartition;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.aspectj.weaver.ast.Var;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import org.springframework.kafka.support.serializer.JsonSerializer;
import org.springframework.util.backoff.FixedBackOff;

import java.util.Map;

//@Configuration
@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false",
        matchIfMissing = false
)
@Configuration
public class KafkaConfig {
    @Value("${spring.kafka.bootstrap-servers}")
    private String bootsrapServer;
    @Value("${kafka.topic.inventory}")
    private String inventoryTopic;

    @Value("${kafka.topic.shipped}")
    private String shippedTopic;
    @Value("${kafka.topic.received}")
    private String receivedTopic;
    @Value("${kafka.topic.lifecycle}")
    private String lifecycleTopic;
    @Value("${kafka.topic.vrs}")
    private String vrsTopic;

    @Value("${kafka.topic.epcis}")
    private String epcisTopic;
    @Value("${kafka.topic.order}")
    private String orderTopic;
    @Value("${kafka.topic.payment}")
    private String paymentTopic;

    @Bean
    public DefaultKafkaProducerFactory<String, Object> producerFactory() {
        return new DefaultKafkaProducerFactory<>(Map.of(
                ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootsrapServer,
                ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class,
                ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class
        ));
    }

    @Bean
    public KafkaTemplate<String, Object> kafkaTemplate() {
        return new KafkaTemplate<>(producerFactory());
    }

    @Bean
    public DefaultKafkaConsumerFactory<String, Object> consumerFactory() {
        return new DefaultKafkaConsumerFactory<>(Map.of(
                ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootsrapServer,
                ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class,
                ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class,
                JsonDeserializer.TRUSTED_PACKAGES, "*"
        ));
    }

    @Bean
    public DefaultErrorHandler defaultErrorHandler() {
        var recoverer = new DeadLetterPublishingRecoverer(
                kafkaTemplate(), (consumerRecord, e) -> {
                 String originalTopic =    consumerRecord.topic();
                 if(originalTopic.equals(inventoryTopic)){
                  return    new TopicPartition(inventoryTopic + ".DLT", consumerRecord.partition());
                 } else if (originalTopic.equals(shippedTopic)) {
                     return    new TopicPartition(shippedTopic + ".DLT", consumerRecord.partition());
                 } else if (originalTopic.equals(receivedTopic)) {
                     return    new TopicPartition(receivedTopic + ".DLT", consumerRecord.partition());
                 }else if(originalTopic.equals(lifecycleTopic)){
                     return    new TopicPartition(lifecycleTopic + ".DLT", consumerRecord.partition());
                 }else if(originalTopic.equals(vrsTopic)) {
                     return new TopicPartition(vrsTopic + ".DLT",consumerRecord.partition());
                 }else if(originalTopic.equals(epcisTopic)) {
                     return new TopicPartition(epcisTopic + ".DLT",consumerRecord.partition());
                 }else if(originalTopic.equals(orderTopic)) {
                     return new TopicPartition(orderTopic + ".DLT",consumerRecord.partition());
                 }else {
                     return new TopicPartition(paymentTopic + ".DLT",consumerRecord.partition());
                 }
        });
        return new DefaultErrorHandler(recoverer, new FixedBackOff(1000L, 3L));
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, Object> concurrentKafkaListenerContainerFactory() {
        var r = new ConcurrentKafkaListenerContainerFactory<String, Object>();
        r.setConsumerFactory(consumerFactory());
        r.setCommonErrorHandler(defaultErrorHandler());
        return r;
    }


}
