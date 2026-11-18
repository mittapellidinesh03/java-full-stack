package com.arrays;

public class Equilibrium {
	// arr={1,3,5,2,2}
	public static void main(String[] args) {
		int[] arr = { 1, 3, 5, 2, 2 };
		
		int sum1=0;
		int sum2=0;
		
		for(int i=0;i<arr.length;i++) {
		
			for(int j=0;j<i;j++) {
				sum1=sum1+arr[j];
			}
			for(int j=i+1;j<arr.length;j++) {
				sum2=sum2+arr[j];
			}
			if(sum1==sum2) {
				System.out.println(arr[i]);
				return;
			}
			  
		}
System.out.println("no Equilibrium number found");
	}

}
