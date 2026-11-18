package com.arrays;

public class NegetiveElememts {

	public static void main(String[] args) {
		int[] arr = { 2, -2, 4, 5, -3, -1, 0 };
		//                   i  j
		int temp = 0;
		for (int i = 0; i < arr.length; i++) {
			for (int j = i+1; j < arr.length; j++) {
				if (arr[j] < 0) {
					temp = arr[j];
					arr[j] = arr[i];
					arr[i] = temp;
				}
				
			}
			System.out.print(arr[i]+" ");
		}
	}

}
