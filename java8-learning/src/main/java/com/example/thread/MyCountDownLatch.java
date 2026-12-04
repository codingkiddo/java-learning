package com.example.thread;

public final class MyCountDownLatch {

	private final Object lock = new Object();

	private int count;

	public MyCountDownLatch(int count) {

		if (count < 0) {
			throw new IllegalArgumentException("count cannot be negative");
		}

		this.count = count;
	}

	public void countDown() {

		synchronized (lock) {

			if (count == 0) {
				return;
			}

			count--;
		}
	}

	public long getCount() {

		synchronized (lock) {
			return count;
		}
	}
}