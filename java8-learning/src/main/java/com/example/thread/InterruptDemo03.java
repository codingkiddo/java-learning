package com.example.thread;

public class InterruptDemo03 {

	public static void main(String[] args) throws InterruptedException {

		Thread t1 = new Thread(() -> {

			try {
				System.out.println("Worker started");

				Thread.sleep(10000);

				System.out.println("Worker completed");

			} catch (InterruptedException e) {

				System.out.println("Worker interrupted");
			}

			System.out.println("Worker exiting");

		}, "worker");

		t1.start();

		Thread.sleep(1000);

		t1.interrupt();
	}
}