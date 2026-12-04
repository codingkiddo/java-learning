package com.example.thread;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

public class UnsafeMain {

	public static void main(String[] args) throws Exception {

		Field field = Unsafe.class.getDeclaredField("theUnsafe");

		field.setAccessible(true);

		Unsafe unsafe = (Unsafe) field.get(null);

		System.out.println(unsafe);

		long offset = unsafe.objectFieldOffset(Counter.class.getDeclaredField("value"));

		System.out.println("Field offset: " + offset);
	}
}