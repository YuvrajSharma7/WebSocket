package com.yuvraj.web.socket.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;

@Slf4j
public class NotificationController {

    @MessageMapping("/sendMessage") // maps to /app/sendMessage including prefix
    @SendTo("/topic/notifications") // clients subscribed to /topic/notifications will receive the message
    public String sendMessage(String message) {
        System.out.println("Hello from sendMessage method");
        log.info("message sent: {}", message);
        return message;
    }
}
