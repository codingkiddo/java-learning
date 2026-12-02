package com.example.thread;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

public class MyFutureTaskMain02 {

	public static void main(String[] args) throws InterruptedException, ExecutionException {

		Callable<Integer> callable = () -> {
			Thread.sleep(3000);
			throw new IllegalStateException("Computation failed");
		};

		MyFutureTask<Integer> futureTask = new MyFutureTask<>(callable);

		Thread t1 = new Thread(futureTask, "worker");

		t1.start();

		System.out.println("Waiting for result...");

		Integer result = futureTask.get();

		System.out.println("Result: " + result);

	}

}
