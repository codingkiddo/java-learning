package com.example.thread;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

public class CountDownLatchMain01 {

	public static void main(String[] args) throws InterruptedException {

//		AtomicReference<String> ref = new AtomicReference<String>("A");
//		
//		Thread t1 = new Thread(() -> {
//			String expected = ref.get();
//			ref.compareAndSet(expected, "C");
//		});
//		
//		Thread t2 = new Thread(() -> {
//			ref.set("B");
//			ref.set("A");
//		});
//		
//		t1.start();
//		t2.start();
//		
//		t1.join();
//		t2.join();
//		
//		System.out.println("Ref: " + ref.get());
		
		MyCountDownLatch latch =
                new MyCountDownLatch(3);

        System.out.println(latch.getCount());

        latch.countDown();
        System.out.println(latch.getCount());

        latch.countDown();
        System.out.println(latch.getCount());

        latch.countDown();
        System.out.println(latch.getCount());

        latch.countDown();
        System.out.println(latch.getCount());

        
        CountDownLatch countDownLatch = new CountDownLatch(-1);
		
	}

}
