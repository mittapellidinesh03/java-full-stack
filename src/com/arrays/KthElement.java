package com.arrays;

public class KthElement {

	public static void main(String[] args) {
		int k = 2;
		int max = 0;
		int large=Integer.MAX_VALUE;

		int[] arr = { 4, 5, 7, 1, 3 };
		for (int i = 0; i <k; i++) {
			
			for (int j = 0; j < arr.length; j++) {
				
				if (arr[i] >max && arr[i]<large) {
					max = arr[i];
				}
				large=max;
			}
		}
		System.out.println("Kth Element:"+large);
	}

}
