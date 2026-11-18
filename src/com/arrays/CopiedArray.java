package com.arrays;

public class CopiedArray {

	public static void main(String[] args) {
		int[] a = { 2, 5, 6, 8, 6, 9, 9 };
		int start= 0;
		int end=a.length-1;
			while(start<end)
			{
				int temp=a[start];
				a[start]=a[end];
				a[end]=temp;
				start++;
				end--;
			}
			for(int i=a.length-1;i>=0;i--) {
				System.out.print (a[i]+" ");
			}
			System.out.println();
			for (int num:a) {
				System.out.print( num +" ");
			}
		}
	}

