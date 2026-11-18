package com.arrays;

import java.util.Scanner;

public class LeaderElements {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size:");
		int size = sc.nextInt();
		int[] arr = new int[size];
		int j;
		System.out.println("enter array elements:");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		for (int i = 0; i < arr.length; i++) {
			for (j = i + 1; j < arr.length; j++) {
				if (arr[i] <= arr[j])
					break;
			}
			if (j == size) {
				System.out.print(arr[i] + " ");
			}
		}
	}
}
