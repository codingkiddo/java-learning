package com.example.thread;

import java.util.ArrayDeque;
import java.util.Deque;

public class SingleThreadExecutor {

	private final Object lock = new Object();
	private final Deque<Runnable> queue = new ArrayDeque<>();
	private final Thread worker;
	
	// Accessed only while holding lock.
    private boolean shutdown;
    
    public SingleThreadExecutor() {
        worker = new Thread(this::runWorker, "single-worker");
        worker.start();
    }

    private void runWorker() {
    	
    }
}
