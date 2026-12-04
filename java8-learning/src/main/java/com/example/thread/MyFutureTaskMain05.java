package com.example.thread;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;

public class MyFutureTaskMain05 {
	public static void main(String[] args) throws Exception {

		CountDownLatch started = new CountDownLatch(1);

		Callable<Integer> callable = () -> {
			System.out.println("Worker started");
			started.countDown();
			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				System.out.println("Worker interrupted");
				throw e;
			}
			System.out.println("Worker completed");
			return 100;
		};

		MyFutureTask<Integer> futureTask = new MyFutureTask<>(callable);
		Thread t1 = new Thread(futureTask, "worker");
		t1.start();
		started.await();
		boolean cancelled = futureTask.cancel(false);
		System.out.println("Cancel: " + cancelled);
		System.out.println("Done: " + futureTask.isDone());
		System.out.println("Cancelled: " + futureTask.isCancelled());

		try {
			System.out.println(futureTask.get());
		} catch (CancellationException e) {
			System.out.println("Task was cancelled");
		}

		t1.join();
	}
}
