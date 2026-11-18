package com.arrays;

public class NonRepetiveElements {

	public static void main(String[] args) {
		
		int[] arr = { 10, 11, 23,15, 11, 10,1, 12, 10, 12,1};
		boolean[] arr1 = new boolean[arr.length];//{ , , , , , }
		for (int i = 0; i < arr.length; i++) {
			int count = 0;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					count++;
					arr1[j] = true;
				}
			}
			if (count == 0) {
				System.out.println(arr[i]);
			break;
			}
		}
	}

}
