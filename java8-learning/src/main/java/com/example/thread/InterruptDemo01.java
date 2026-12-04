package com.example.thread;

public class InterruptDemo01 {

    public static void main(String[] args) {

        Thread current = Thread.currentThread();

        System.out.println(current.isInterrupted());

        current.interrupt();

        System.out.println(current.isInterrupted());
        System.out.println(current.isInterrupted());
        System.out.println(current.isInterrupted());
    }
}