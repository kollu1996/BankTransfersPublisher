package com.banking.publisher.Service;



import com.banking.publisher.DTO.Transaction;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.google.cloud.spring.pubsub.core.PubSubTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;




@Service
public class TransactionPublisherService {

    private final PubSubTemplate pubSubTemplate;
    private final ObjectMapper objectMapper;
    private final String topic;

    public TransactionPublisherService(
            PubSubTemplate pubSubTemplate,
            ObjectMapper objectMapper,
            @Value("${app.pubsub.topic}") String topic) {
        this.pubSubTemplate = pubSubTemplate;
        this.objectMapper = objectMapper;
        this.topic = topic;
    }

    public String publish(Transaction message) {
        try {
            String payload = objectMapper.writeValueAsString(message);
            return pubSubTemplate.publish(topic, payload).get();
        } catch (Exception e) {
            throw new RuntimeException("Failed to publish transaction", e);
        }
    }
}
