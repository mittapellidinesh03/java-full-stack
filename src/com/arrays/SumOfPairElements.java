package com.arrays;

public class SumOfPairElements {

	public static void main(String[] args) {
		int target = 6;
		int[] arr = { 1, 2, 3, 4, 5 };
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] + arr[j] == target) {
					System.out.println(arr[i] + " " + arr[j]);
				}
			}
		}
	}

}
