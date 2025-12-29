package com.example.EmailNotificationService.handler;

import com.example.EmailNotificationService.dto.ProductCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@KafkaListener(topics = "product-created-events-topic", groupId = "product-created-events")
//used to mark a method as a target for incoming messages from kafka topic
public class ProductEventHandler {
    private Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    @KafkaHandler
    public void handle(ProductCreatedEvent productCreatedEvent) {
        try {
            LOGGER.info("Received a new event: " + productCreatedEvent.getName());
        } catch (Exception e) {
            LOGGER.error("ACTUAL ERROR IN LISTENER: ", e);
            throw e; // rethrow to keep the retry behavior if desired
        }
    }
}
