package com.arrays;

public class ArraySort {

	public static void main(String[] args) {
		int[] arr = { 2, 4, 8, 5, 5, 1, 6, 3 };
		System.out.println("sorted Array:");
		for (int i = 0; i <= arr.length - 1; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] > arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
			System.out.print(arr[i] + " ");
		}

	}
}
