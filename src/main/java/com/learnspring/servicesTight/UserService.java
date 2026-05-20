package com.learnspring.servicesTight;

public class UserService {

    // Tight Coupling - currently this works for SMS Notification, but what if we need to send Audio/Video/Email, we are going to create another service and create the object of that in this file. Here classes are tightly coupled. Change in one file requires change in other file. Also, the name of the method might be changed there and need to change here
    SMSNotificationService ns = new SMSNotificationService();
    public void notifyUser(String message){
        ns.sendSMS(message);
    }
}