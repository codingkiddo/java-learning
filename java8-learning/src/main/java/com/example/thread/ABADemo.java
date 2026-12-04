package com.example.thread;

import java.util.concurrent.atomic.AtomicStampedReference;

public class ABADemo {

	public static void main(String[] args) {

		AtomicStampedReference<String> reference = new AtomicStampedReference<>("A", 0);

		int[] stampHolder = new int[1];

		// Thread-1's original observation
		String expected = reference.get(stampHolder);
		int expectedStamp = stampHolder[0];

		// Simulate Thread-2 changing A -> B
		reference.compareAndSet("A", "B", 0, 1);

		// Simulate Thread-2 changing B -> A
		reference.compareAndSet("B", "A", 1, 2);

		// Thread-1 attempts its original CAS
		boolean success = reference.compareAndSet(expected, "C", expectedStamp, expectedStamp + 1);

		System.out.println("Success: " + success);

		System.out.println("Reference: " + reference.getReference());

		System.out.println("Stamp: " + reference.getStamp());
	}
}