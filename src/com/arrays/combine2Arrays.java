package com.arrays;

import java.util.Arrays;

public class combine2Arrays {

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4 };
		int[] b = { 5, 6, 7, 8, 9, 10 };
		int[] c = new int[a.length + b.length];
		System.out.println("Combining two arrays into another array");
		for (int i = 0; i < a.length; i++) {
			c[i] = a[i];
			System.out.print(c[i] + " ");
		}
		for (int i = 0; i < b.length; i++) {
			c[a.length + i] = b[i];
			System.out.print(c[a.length + i] + " ");
		}
	}
}
