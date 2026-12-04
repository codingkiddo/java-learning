package com.example.thread;

public class VolatileDemo01 {

    private static volatile boolean running = true;

    public static void main(String[] args)
            throws InterruptedException {

        Thread worker = new Thread(() -> {

            while (running) {
                // Keep running
            }

            System.out.println("Worker stopped");

        }, "worker");

        worker.start();

        Thread.sleep(3000);

        running = false;

        System.out.println("Main requested stop");
    }
}