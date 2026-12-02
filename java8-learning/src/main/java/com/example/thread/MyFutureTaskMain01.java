package com.example.thread;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

public class MyFutureTaskMain01 {

	public static void main(String[] args) throws InterruptedException, ExecutionException {

		Callable<Integer> callable = () -> {
			System.out.println("Computing: " + Thread.currentThread().getName());
			Thread.sleep(3000);
			return 10 + 20;
		};

		MyFutureTask<Integer> futureTask = new MyFutureTask<>(callable);
		Thread t1 = new Thread(futureTask, "worker");

		t1.start();

		System.out.println("Main: Waiting for result");

		Integer result = futureTask.get();

		System.out.println("Result: " + result);

		System.out.println("Done: " + futureTask.isDone());

	}

}
