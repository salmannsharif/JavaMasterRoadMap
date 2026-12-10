package com.training.multithreading.deadlock;

public class DeadLock {
    public static void main(String[] args) throws InterruptedException {


        /*** Deadlock is a multi-thread concept, Deadlock will occur if two or more threads blocked forever,
           Because each threads are waiting for a resource or locks held by another thread*/


        BankAccount bankAccount1 = new BankAccount();
        BankAccount bankAccount2 = new BankAccount();

        Thread thread1 = new Thread(() -> {
            synchronized (bankAccount1) {
                System.out.println("Thread 1 acquired Account 1");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                synchronized (bankAccount2) {
                    System.out.println("Thread 1 acquired Account 2");
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (bankAccount2) {
                System.out.println("Thread 2 acquired Account 2");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                synchronized (bankAccount1) {
                    System.out.println("Thread 2 acquired Account 1");
                }
            }
        });

        thread1.start();
        thread2.start();

        Thread.sleep(1000);

        System.out.println(thread1.getState());
        System.out.println(thread2.getState());

    }
}
