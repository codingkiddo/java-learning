package com.example.thread;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorServiceMain01 {

	public static void main(String[] args) throws Exception {

		ExecutorService executorService = Executors.newSingleThreadExecutor();

		try {
			Callable<Integer> callable = () -> {
				System.out.println("Callable: " + Thread.currentThread().getName());

				return 10 * 10;
			};

			Runnable runnable = () -> {
				System.out.println("Runnable: " + Thread.currentThread().getName());
			};

			// Synchronous execution
			System.out.println(callable.call());
			runnable.run();

			// Asynchronous execution
			Future<Integer> future1 = executorService.submit(callable);

			Future<?> future2 = executorService.submit(runnable);

			System.out.println(future1.get());
			System.out.println(future2.get());

		} finally {
			executorService.shutdown();
		}
	}

}
