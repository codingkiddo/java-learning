package com.interview.geeksforgeeks;

import java.util.stream.IntStream;

public class LongestSubstringStreams {

	public static void main(String[] args) {

		String s = "geeksforgeeks";
		
		int max = IntStream.range(0, s.length()).max().orElse(0);
		
//		int max = IntStream.range(0, s.length()).map(i -> i).max().orElse(0);
		
		System.out.println("Max: " + max);
		
	}

}
