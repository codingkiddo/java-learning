package com.example.ds;

import java.util.HashSet;
import java.util.Set;

public class DeviceActivityBruteForce {

	public static void main(String[] args) {

		String[] devices = { "A", "B", "A", "C", "A", "B", "C", "A" };
		int k = 2;		
		System.out.println(longestWindow(devices, k));
		
		String[] devices2 = { "A", "B", "A", "B", "A", "B", "B", "C" };
		k = 2;		
		System.out.println(longestWindow(devices2, k));

	}

	public static int longestWindow(String[] devices, int k) {

		int maxSize = 0;
		
		for ( int i=0; i<devices.length; i++ ) {
			Set<String> distinct = new HashSet<>();
			for(int j=i; j<devices.length; j++) {
				distinct.add(devices[j]);
				if(distinct.size() >k) {
					break;
				}
				maxSize = Math.max(maxSize, j-i+1);
			}
		}
		
		return maxSize;
	}
}
