package com.training.solid_principles;


/**
 * OCP - This principle say's A class should open for extension and closed for modification !
 *       For example if we want to add any new feature or functionality in near future we need to achieve this without
 *       touching existing code, We can achieve this with the help of interface, abstract, polymorphism.
 */

interface NotificationSender{
    void send();
}
class EmailServiceClass implements NotificationSender{
    @Override
    public void send() {
        System.out.println("Email send...");
    }
}

// Near future I'm adding another service for sending SMS without disturbing email service

class SmsService implements NotificationSender{

    @Override
    public void send() {
        System.out.println("Sms send...");
    }
}



public class OpenClosePrinciple {
    public static void main(String[] args) {


    }
}
