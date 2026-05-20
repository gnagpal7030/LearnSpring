package com.learnspring.servicesLoose;

public class EmailNotificationService implements NotificationService {
    @Override
    public void sendNotification(String message) {
        System.out.println("Email Sent: " + message);
    }
}
