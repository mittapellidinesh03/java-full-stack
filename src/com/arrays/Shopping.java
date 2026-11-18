package com.arrays;

public class Shopping {

	public static void main(String[] args) {
		int sum = 0;
		int[] arr = { 2000, 200, 500, 10000, 7500 };
		int max = arr[0];
		int min = arr[0];
		for (int i = 0; i < arr.length; i++) {

			if (arr[i] > max) {
				max = arr[i];
			}
			if (arr[i] < min) {
				min = arr[i];
			}

			if (arr[i] > 500) {
				System.out.println(arr[i]);
			}
			sum = sum + arr[i];
		}
		System.out.println("Highest Amount of Products:" + max);
		System.out.println("Lowest Amount of Products:" + min);
		System.out.println("Total Price of Products:" + sum);

	}

}
