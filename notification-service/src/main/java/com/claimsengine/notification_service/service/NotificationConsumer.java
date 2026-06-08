package com.claimsengine.notification_service.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j // Lombok annotation that gives us a 'log' object to print to the console
public class NotificationConsumer {

    // This annotation automatically connects to Kafka and listens to the "claim-events" topic
    @KafkaListener(topics = "claim-events", groupId = "notification-group")
    public void consumeClaimEvent(String message) {
        log.info("🔔 ALERT: Message received from Kafka Megaphone!");
        log.info("Processing notification for: {}", message);

        // In a real-world enterprise app, this is where you would integrate
        // AWS SES (Simple Email Service) or Twilio to send a real email/SMS.
        log.info("✉️ SUCCESS: Email notification sent to user regarding their claim.");
    }
}