package com.arrays;

import java.util.Scanner;

public class SearchByElement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter an element");
		int n = sc.nextInt();
		int[] arr = { 2, 4, 5, 6, 5, 9 };
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == n) { // entered an element and gives index
				System.out.println("element at Index:" + i);
			} 
		}
		for(int i=0;i<arr.length;i++) {
			i =sc.nextInt(); // serched with index amd given an element
			System.out.println(arr[i]);
		}
	}

}
