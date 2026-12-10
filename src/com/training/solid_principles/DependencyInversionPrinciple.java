package com.training.solid_principles;

//Abstaction
interface MessageSender{
    void send(String message);
}

// Low-level module 1 (Depends on Abstraction)
class EmailSender implements MessageSender {

    @Override
    public void send(String message) {
        System.out.println("Sending Email: " + message);
    }
}

// Low-level module 2 (Depends on Abstraction)
class SmsSender implements MessageSender {
    @Override
    public void send(String message) {
        System.out.println("Sending SMS: " + message);
    }
}

//High-level module 3( Depends only on abstraction)
class NotificationService{

    private final MessageSender messageSender;

    NotificationService(MessageSender messageSender) {
        this.messageSender = messageSender;
    }

    public void notifyUser(String message){
        messageSender.send(message);
    }
}


public class DependencyInversionPrinciple {
    /**
     * This principle says High-level modules should not depend directly on low-level modules. Both should depend on abstractions.
     */

    public static void main(String[] args) {

        MessageSender email = new EmailSender();
        NotificationService emailService = new NotificationService(email);
        emailService.notifyUser("Welcome!");

        MessageSender sms = new SmsSender();
        NotificationService smsService = new NotificationService(sms);
        smsService.notifyUser("Your OTP is 1234");



    }
}
