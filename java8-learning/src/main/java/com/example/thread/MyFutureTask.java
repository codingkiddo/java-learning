package com.example.thread;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

public class MyFutureTask<V> implements Runnable {

	private Callable<V> callable;
	private V result;
	private boolean done;
	private Throwable failure;
	private final Object lock = new Object();

	public MyFutureTask(Callable<V> callable) {
		this.callable = callable;
	}

	@Override
	public void run() {
		V computedResult = null;
		Throwable computedFailure = null;
		
		try {
			computedResult = callable.call();
		} catch (Throwable t) {
	        computedFailure = t;
	    }
		synchronized (lock) {
			result = computedResult;
			done = true;
			failure = computedFailure;
			lock.notifyAll();
		}
	}

	public V get() throws InterruptedException, ExecutionException {
		synchronized (lock) {
			while ( !done ) {
				lock.wait();
			}
			if (failure != null) {
				throw new ExecutionException(failure);
			}
			return result;
		}
	}

	public boolean isDone() {
		synchronized (lock) {
			return done;
		}
	}

}
