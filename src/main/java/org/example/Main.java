package org.example;


import com.learnspring.servicesBeans.GreetingService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
     static void main() {
//        UserService us = new UserService();
//        us.notifyUser("Your recharge was successful");
//
//        UserService us = new UserService(new EmailNotificationService());
//        us.sendNotification("Your recharge was successful");

        ApplicationContext context = new ClassPathXmlApplicationContext("applicationBeanContext.xml");

        GreetingService gc = (GreetingService) context.getBean("greetingBean");
        gc.sayHello();

    }
}
