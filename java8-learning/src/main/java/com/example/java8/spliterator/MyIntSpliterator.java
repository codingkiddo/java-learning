package com.example.java8.spliterator;

import java.util.Objects;
import java.util.function.IntConsumer;

public interface MyIntSpliterator {

	boolean tryAdvance(IntConsumer action);
	
	default void forEachRemaining(IntConsumer action) {
		Objects.requireNonNull(action);
		while ( tryAdvance(action) ) {}
	}
	
}
