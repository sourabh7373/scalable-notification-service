package com.sourabh.notification.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import com.sourabh.notification.model.Notification;

@Service
public class NotificationProducer {
    @Autowired
    private KafkaTemplate<String, Notification> kafkaTemplate;
    private static final String TOPIC = "notifications";
    public void sendNotification(Notification notification){
        kafkaTemplate.send(TOPIC, notification);
    }
}