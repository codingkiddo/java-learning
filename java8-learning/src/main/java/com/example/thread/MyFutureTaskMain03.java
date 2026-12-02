package com.example.thread;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

public class MyFutureTaskMain03 {
	public static void main(String[] args) throws InterruptedException {

		Callable<Integer> callable = () -> {

			Thread.sleep(3000);

			throw new IllegalStateException("Computation failed");
		};

		MyFutureTask<Integer> futureTask = new MyFutureTask<>(callable);

		Thread t1 = new Thread(futureTask, "worker");

		t1.start();

		try {

			System.out.println("Waiting for result...");

			Integer result = futureTask.get();

			System.out.println("Result: " + result);

		} catch (ExecutionException e) {

			System.out.println("Exception: " + e);

			System.out.println("Cause: " + e.getCause());

			System.out.println("Message: " + e.getCause().getMessage());
		}

		System.out.println("Done: " + futureTask.isDone());
	}

}
