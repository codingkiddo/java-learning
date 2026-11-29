package com.example.java8.spliterator;

import java.util.function.IntConsumer;

public class Main01 {

	public static void main(String[] args) {

		IntConsumer action = num -> {
			System.out.println(num);
		};
		
		action.accept(10);
	}

}
