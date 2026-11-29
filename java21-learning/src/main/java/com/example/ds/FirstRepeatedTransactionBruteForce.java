package com.example.ds;

public class FirstRepeatedTransactionBruteForce {

	public static void main(String[] args) {

		
		String[] ids = {"TX9", "TX2", "TX9", "TX2", "TX4"};

		System.out.println(firstDuplicate(ids));
		
	}

	private static String firstDuplicate(String[] ids) {
		
		for ( int i=0; i<ids.length; i++) {
			for ( int j=0; j<i; j++) {
				if (ids[i].equals(ids[j])) {
	                return ids[i];
	            }
			}
		}
		
		return "";
	}

}
