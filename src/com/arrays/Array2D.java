package com.arrays;

public class Array2D {

	public static void main(String[] args) {
		int[][] arr = new int[3][4];
		arr[0][0] = 10;
		arr[0][1] = 11;
		arr[0][2] = 12;
		arr[0][3] = 13;

		arr[1][0] = 14;
		arr[1][1] = 15;
		arr[1][2] = 16;
		arr[1][3] = 17;

		arr[2][0] = 18;
		arr[2][1] = 19;
		arr[2][2] = 20;
		arr[2][3] = 21;

		for (int ar[] : arr) {
			for (int a : ar) {
				System.out.print(a+" ");
			}
			System.out.println();
		}
	}

}
