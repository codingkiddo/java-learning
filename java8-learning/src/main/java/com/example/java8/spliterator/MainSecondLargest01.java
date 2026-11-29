package com.example.java8.spliterator;

public class MainSecondLargest01 {

	public static void main(String[] args) {

		int[] nums = {10, 20, 30, 40, 50};
		MyIntSpliterator intSpliterator = new IntArraySpliterator(nums);
		while (intSpliterator.tryAdvance(System.out::println) ) {}
	}

}
