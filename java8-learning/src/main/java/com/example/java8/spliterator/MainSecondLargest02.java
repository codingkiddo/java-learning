package com.example.java8.spliterator;

public class MainSecondLargest02 {

	public static void main(String[] args) {

		int[] nums = { 10, 20, 30, 40, 50 };
		MyIntSpliterator spliterator = new IntArraySpliterator(nums);

		System.out.println("Single traversal:");
		spliterator.tryAdvance(System.out::println);

		System.out.println("Bulk traversal:");
		spliterator.forEachRemaining(System.out::println);

		System.out.println("Remaining elements:");
		System.out.println(spliterator.tryAdvance(System.out::println));

	}

}
