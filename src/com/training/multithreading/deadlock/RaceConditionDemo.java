package com.training.multithreading.deadlock;

public class RaceConditionDemo {
    static int count = 0;

    public static void main(String[] args) throws InterruptedException {

        /** A race condition occurs when multiple threads try to read and modify the same shared data at the same time
         * without synchronization, leading to unpredictable or corrupted results—like two threads incrementing a counter and
         * overwriting each other's updates."
         * */


        // Two threads incrementing the same variable 10,000 times each
        Runnable task = () -> {
            for (int i = 0; i < 10000; i++) {
                count++; // Not atomic: read -> add 1 -> write
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        // Wait for both threads to finish
        t1.join();
        t2.join();

        // Expected: 20000 | Actual: Often less (e.g., 14532)
        System.out.println("Final count: " + count);
    }
}
