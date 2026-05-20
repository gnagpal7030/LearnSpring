package com.learnspring.servicesLoose;

public class UserService {

    // Loose Coupling
    public NotificationService notificationService;

    /*
    Dependency Injection - inject the dependency in either of the:
    1. Constructor Dependency - mostly used
    2. Setter Method Dependency
    3. Setting up directly with the field
     */

    public UserService(NotificationService service) {
        this.notificationService = service;
    }

    public void sendNotification(String message) {
        notificationService.sendNotification(message);
    }

}
