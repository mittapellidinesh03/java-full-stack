package com.arrays;

import java.util.Scanner;

public class EvenOddArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr=new int[6];
		 int count=0;
		 int count1=0;		
		System.out.println("enter your elements:");
		for(int i=0;i<arr.length;i++) {
			arr[i] =sc.nextInt();
			if(arr[i]%2!=0) {
				count++;
			}
			if(arr[i]%2==0) {
				count1++;
			}
		}
		System.out.println("Count of even numbers:"+count1);
		System.out.println("Count of odd numbers:"+count);

	}

}
