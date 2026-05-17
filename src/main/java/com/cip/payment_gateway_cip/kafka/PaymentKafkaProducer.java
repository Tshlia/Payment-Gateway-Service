package com.cip.payment_gateway_cip.kafka;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentKafkaProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public void publishSuccess(String message) {
        kafkaTemplate.send("transaction.success", message);
    }
}
