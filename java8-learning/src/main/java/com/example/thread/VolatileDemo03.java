package com.example.thread;

public class VolatileDemo03 {

	private static int result;

	private static volatile boolean done;

	public static void main(String[] args) {

		Thread worker = new Thread(() -> {

			result = 100;

			done = true;

		});

		worker.start();

		while (!done) {
		}

		System.out.println(result);
	}
}