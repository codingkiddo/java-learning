package com.interview.geeksforgeeks;

public class LongestSubstringWithoutRepeatingCharactersNaiveApproach {

	public static void main(String[] args) {
		String s = "abcbcdxyz";
//		String s = "geeksforgeeks";
		System.out.println("Longest : " + longestUniqueSubstr(s));
	}

	static int longestUniqueSubstr(String s){
		int n = s.length();
		int res = 0;
		
		for ( int i=0; i<n; i++) {
			boolean v[] = new boolean[26];
			for ( int j=i; j<n; j++) {
				int index = s.charAt(j) - 'a';
				if (v[index]) {
					break;
				} else {
					v[index] = true;
					res = Math.max(res, j - i + 1);
				}
			}
		}
		return res;
	}
}
