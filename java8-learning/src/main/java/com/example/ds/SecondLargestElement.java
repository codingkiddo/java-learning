package com.example.ds;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Stream;

public class SecondLargestElement {

	public static void main(String[] args) {

		int a[] = {7, 7, 3};
		System.out.println("Second Largest Element : " + findSeconfLargest(a));
		
		a = new int[]{3, 5, 1, 4, 9};
		System.out.println("Second Largest Element : " + findSeconfLargest(a));
		
		a = new int[]{10};
		System.out.println("Second Largest Element : " + findSeconfLargest(a));
		
		a = new int[]{10, 20, 20, 5, 15};
		System.out.println("Second Largest Element : " + findSeconfLargest(a));
		
		a = new int[]{7, 7, 3};
		System.out.println("Second Largest Element : " + findSeconfLargestUsingStreams(a));
		
		a = new int[]{3, 5, 1, 4, 9};
		System.out.println("Second Largest Element : " + findSeconfLargestUsingStreams(a));
		
		a = new int[]{10};
		System.out.println("Second Largest Element : " + findSeconfLargestUsingStreams(a));
		
		a = new int[]{10, 20, 20, 5, 15};
		System.out.println("Second Largest Element : " + findSeconfLargestUsingStreams(a));
		
	}

	private static int findSeconfLargest(int[] a) {
		
		long largest = Long.MIN_VALUE;
		long secondLargest = Long.MIN_VALUE;
		
		for ( int num : a ) {
			if ( num > largest ) {
				secondLargest = largest;
				largest = num;
			} else if ( num < largest && num > secondLargest ) {
				secondLargest = num;
			}
		}
		
		return (secondLargest == Long.MIN_VALUE ? -1 : (int)secondLargest);
	}
	
	private static int findSeconfLargestUsingStreams(int[] a) {
//		int result = Arrays.stream(a).distinct().boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(-1);
		
		int largest = Arrays.stream(a).max().orElse(Integer.MIN_VALUE); 
		int result = Arrays.stream(a).filter(n -> n<largest).max().orElse(-1);
		return  result;
	}

}
