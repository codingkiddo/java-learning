package com.example.thread;

import java.util.concurrent.atomic.AtomicBoolean;

public class AtomicBooleanDemo {

    public static void main(String[] args) {

        AtomicBoolean flag = new AtomicBoolean(false);

        System.out.println(flag.get());

        boolean result = flag.compareAndSet(false, true);

        System.out.println(result);

        System.out.println(flag.get());
    }
}