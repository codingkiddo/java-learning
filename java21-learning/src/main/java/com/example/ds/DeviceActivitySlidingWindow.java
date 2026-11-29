package com.example.ds;

import java.util.HashMap;
import java.util.Map;

public class DeviceActivitySlidingWindow {
	public static int longestWindow(String[] devices, int k) {

		Map<String, Integer> frequency = new HashMap<>();

		int left = 0;
		int maxLength = 0;

		for (int right = 0; right < devices.length; right++) {

			String current = devices[right];

			frequency.merge(current, 1, Integer::sum);

			while (frequency.size() > k) {

				String leftDevice = devices[left];

				int count = frequency.get(leftDevice) - 1;

				if (count == 0) {
					frequency.remove(leftDevice);
				} else {
					frequency.put(leftDevice, count);
				}

				left++;
			}

			maxLength = Math.max(maxLength, right - left + 1);
		}

		return maxLength;
	}

	public static void main(String[] args) {

		String[] devices = { "A", "B", "A", "C", "C", "B", "B" };

		System.out.println(longestWindow(devices, 2));
	}

}
