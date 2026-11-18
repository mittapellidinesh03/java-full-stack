package com.arrays;

public class Practice {
	public static void main(String[] args) {

		int a[] = { 2, 8, 6, 21, 26, 5, 2 };
		int max = a[0];
		int min = a[0];
		int secondmax = Integer.MIN_VALUE;
		int secondmin = Integer.MAX_VALUE;
		for (int i = 0; i < a.length; i++) {
			if (a[i] > max) {
				secondmax=max;
				max = a[i];
			}
			else if (a[i] > secondmax && a[i] != max) {
				secondmax = a[i];
			}
		}
		for (int i = 0; i < a.length; i++) {
		
			if(a[i]<min) {
				secondmin =min;
				min=a[i];
			}
			else if (a[i]<secondmin && a[i] !=min) {
				secondmin = a[i];
			}
		}
		System.out.println(max);
		System.out.println(secondmax);
		System.out.println(min);
		System.out.println(secondmin);
	}

}
