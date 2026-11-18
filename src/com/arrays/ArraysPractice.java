package com.arrays;

import java.util.Scanner;

public class ArraysPractice {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int sum = 0;
		double avg=0;
		System.out.println("enter array size:");
		int size = sc.nextInt();
		int[] arr = new int[size];
		System.out.println("enter array elements:");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
			sum = sum + arr[i];
			avg=(sum/size);
		}
		System.out.println("sum of arr:"+sum);
		System.out.println("Avg of arr:"+avg);
	}
}
