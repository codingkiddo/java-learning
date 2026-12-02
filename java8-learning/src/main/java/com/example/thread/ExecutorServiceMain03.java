package com.example.thread;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

public class ExecutorServiceMain03 {

	public static void main(String[] args) throws Exception {

		Callable<Integer> callable = () -> {
			Thread.sleep(3000);
			return 10 + 20;
		};

		FutureTask<Integer> futureTask = new FutureTask<>(callable);
//		Thread t1 = new Thread(futureTask);
//		t1.start();
		
		Integer result = futureTask.get(5, TimeUnit.SECONDS);
		System.out.println("Result: " + result);
	}
}
