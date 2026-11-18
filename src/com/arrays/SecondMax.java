package com.arrays;

public class SecondMax {

	public static void main(String[] args) {
		int[] arr = { 39, 40, 30, 35, 30, 40 };
		int max = arr[0];
		int secondmax = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] >max) {
				max = arr[i];
			}
			if (arr[i] > secondmax && arr[i] != max) {
				secondmax = arr[i];
			}
		}
		System.out.println(max);
		System.out.println(secondmax);
	}

}
