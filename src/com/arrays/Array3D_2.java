package com.arrays;

public class Array3D_2 {

	public static void main(String[] args) {
		int[][][] arr = new int[3][2][3];// 0 1 2--> 0 1-->0 1 2
		arr[0][0][0] = 1;
		arr[0][0][1] = 2;
		arr[0][0][2] = 3;
		arr[0][1][0] = 4;
		arr[0][1][1] = 5;
		arr[0][1][2] = 6;
		arr[1][0][0] = 7;
		arr[1][0][1] = 8;
		arr[1][0][2] = 9;
		arr[1][1][0] = 10;
		arr[1][1][1] = 11;
		arr[1][1][2] = 12;
		arr[2][0][0] = 13;
		arr[2][0][1] = 14;
		arr[2][0][2] = 15;
		arr[2][1][0] = 16;
		arr[2][1][1] = 17;
		arr[2][1][2] = 18;
		for (int a[][] : arr) {
			for (int a1[] : a) {
				for (int a2 : a1) {
					System.out.print(a2+" ");
				}
				System.out.println();
			}
			System.out.println();
		}
	}

}
