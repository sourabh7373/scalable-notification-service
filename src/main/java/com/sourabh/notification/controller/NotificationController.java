package com.sourabh.notification.controller;

import org.springframework.web.bind.annotation.*;
import com.sourabh.notification.model.Notification;
import com.sourabh.notification.service.NotificationProducer;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/notifications")
public class NotificationController {
    @Autowired
    private NotificationProducer producer;
    @PostMapping
    public String sendNotification(@RequestBody Notification notification){
        producer.sendNotification(notification);
        return "Notification sent";
    }
}