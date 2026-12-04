package com.example.thread;

public class InterruptDemo02 {

    public static void main(String[] args) {

        Thread.currentThread().interrupt();

        System.out.println(Thread.interrupted());
        System.out.println(Thread.interrupted());
        System.out.println(Thread.interrupted());
    }
}