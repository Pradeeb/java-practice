package com.java.practice.array;

import java.util.Arrays;

public class Q4FindingMissingElement {

	public static void main(String[] args) {
		
		int[] numbers= {1,3,4,5,6};
		
		System.out.println(missingNumber(numbers));
		
	}
	
	static int missingNumber(int arr[]) {
		
		Arrays.sort(arr);
		
		 for (int i = 0; i < arr.length; i++) {

	            if (arr[i] != i + 1) {
	                return i + 1;
	            }
	        }
		return arr.length + 1;
	}

}
