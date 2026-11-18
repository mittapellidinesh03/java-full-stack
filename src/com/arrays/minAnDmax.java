package com.arrays;

import java.util.Scanner;

public class minAnDmax {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = { 23, 4, 67, 2, 54, 58, 5 };
		int min = arr[0];
		int max = arr[0];
		/*for (int a : arr) {
		//	if (a < min)
			//	min = a;
			//else if (a > max)
				//max = a;
		}*/
		for(int i=0;i<arr.length;i++) {
			if (arr[i] < min)
				min = arr[i];
			else if (arr[i]> max)
				max = arr[i];
		}
		System.out.println("max element:"+max);
		System.out.println("min element:"+min);
	}

}
