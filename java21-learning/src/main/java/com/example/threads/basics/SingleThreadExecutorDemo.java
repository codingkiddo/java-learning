package com.example.threads.basics;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThreadExecutorDemo {

	public static void main(String[] args) {

		// Java 21: close() waits for accepted tasks to finish.
        try (ExecutorService executor = Executors.newSingleThreadExecutor()) {
            for (String task : new String[]{"A", "B", "C"}) {
                executor.execute(() ->
                        System.out.println(task + " on " + Thread.currentThread().getName()));
            }
        }
		
	}

}
