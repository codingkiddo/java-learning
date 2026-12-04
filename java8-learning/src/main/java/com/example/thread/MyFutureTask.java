package com.example.thread;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class MyFutureTask<V> implements RunnableFuture<V> {

	private enum State {
		NEW, RUNNING, NORMAL, EXCEPTIONAL, CANCELLED
	}

	private State state = State.NEW;
	private Callable<V> callable;
	private V result;
	private Throwable failure;
	private Thread runner;
	private final Object lock = new Object();

	public MyFutureTask(Callable<V> callable) {
		this.callable = callable;
	}

	@Override
	public void run() {

//		Phase 1: Claim execution
		synchronized (lock) {
			if (state != State.NEW) {
				return;
			}
			state = State.RUNNING;
			runner = Thread.currentThread();
		}

//		Phase 2: Execute computation
		V computedResult = null;
		Throwable computedFailure = null;

		try {
			computedResult = callable.call();
		} catch (Throwable t) {
			computedFailure = t;
		}

//		Phase 3: Publish outcome
		synchronized (lock) {
			if (state == State.RUNNING) {
				result = computedResult;
				failure = computedFailure;
				state = (failure == null) ? State.NORMAL : State.EXCEPTIONAL;
				lock.notifyAll();
			}
			runner = null;
		}

	}

	public V get() throws InterruptedException, ExecutionException, CancellationException {
		synchronized (lock) {
			while (!isTerminalState()) {
				lock.wait();
			}
			return report();
		}
	}

	public boolean isDone() {
		synchronized (lock) {
			return isTerminalState();
		}
	}

	@Override
	public boolean cancel(boolean mayInterruptIfRunning) {
		synchronized (lock) {
			if (state != State.NEW || state != State.RUNNING) {
				return false;
			}
		}
		state = State.CANCELLED;
		try {
			if (mayInterruptIfRunning && runner != null) {
				runner.interrupt();
			}
		} finally {
			lock.notifyAll();
		}
		return true;
	}

	@Override
	public boolean isCancelled() {
		synchronized (lock) {
			return state == State.CANCELLED;
		}
	}

	@Override
	public V get(long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {

		long timeoutNanos = unit.toNanos(timeout);
		long start = System.nanoTime();
		synchronized (lock) {
			while (!isTerminalState()) {
				if (timeoutNanos <= 0) {
					throw new TimeoutException();
				}

				long elapsed = System.nanoTime() - start;
				long remaining = timeoutNanos - elapsed;
				if (remaining <= 0) {
					throw new TimeoutException();
				}
				TimeUnit.NANOSECONDS.timedWait(lock, remaining);
			}
			return report();
		}
	}

	// Caller must hold lock
	private boolean isTerminalState() {
		return state == State.NORMAL || state == State.EXCEPTIONAL || state == State.CANCELLED;
	}

	// Caller must hold lock; state must be terminal
	private V report() throws ExecutionException {
		if (state == State.CANCELLED) {
			throw new CancellationException();
		}

		if (state == State.EXCEPTIONAL) {
			throw new ExecutionException(failure);
		}

		return result;
	}

}
