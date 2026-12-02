package com.example.thread;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorServiceMain02 {

	public static void main(String[] args) throws Exception {

		ExecutorService executor = Executors.newSingleThreadExecutor();
				
		try {

			Callable<Integer> callable = () -> {
				Thread.sleep(3000);
				return 10 + 20;
			};

			Future<Integer> future = executor.submit(callable);

			System.out.println("Task submitted");

			Integer result = future.get();

			System.out.println(result);
		} finally {
			executor.shutdown();
		}
	}

}
