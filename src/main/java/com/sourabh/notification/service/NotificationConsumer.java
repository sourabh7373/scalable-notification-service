package com.sourabh.notification.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import com.sourabh.notification.model.Notification;

@Service
public class NotificationConsumer {
    @KafkaListener(topics = "notifications", groupId = "notification-group")
    public void consume(Notification notification){
        System.out.println("Received: " + notification.getMessage());
    }
}