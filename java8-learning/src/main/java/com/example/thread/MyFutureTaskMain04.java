package com.example.thread;

import java.util.concurrent.Callable;

public class MyFutureTaskMain04 {

	public static void main(String[] args) throws Exception {

		Callable<Integer> callable = () -> {

			System.out.println("Executing: " + Thread.currentThread().getName());

			Thread.sleep(3000);

			return 100;
		};

		MyFutureTask<Integer> futureTask = new MyFutureTask<>(callable);

		Thread t1 = new Thread(futureTask, "Worker-1");
		Thread t2 = new Thread(futureTask, "Worker-2");

		t1.start();
		t2.start();

		System.out.println("Result: " + futureTask.get());

		t1.join();
		t2.join();

		// Try executing the completed task again
		futureTask.run();

		System.out.println("Result: " + futureTask.get());
	}

}
