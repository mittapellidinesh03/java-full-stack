package com.corejava;

import java.util.Arrays;

public class StaticInstance {
	static int a = 10;
	static {
		a = a + 5;
		System.out.println("static block a:" + a);
	}
	{
		a = a + 10;
		System.out.println("instance block a:" + a);
	}

	public StaticInstance() {
		a = a + 20;
		System.out.println("constructor a:" + a);
	}
	static void c1(int[] a1) {
		for(int i=0;i<a1.length-1;i++) {
			a1[i]=a1[i]+a1[i+1];
			a1[i+1]=a1[i]-a1[i+1];
		}
	}

	public static void main(String[] args) {
		System.out.println("Main: a="+a);
		new StaticInstance();
		char[] a= {'j','A','v','A'};
		System.out.println(a);
		int[] n= {1,2,3,4,5};
		System.out.println(n);
		String[] arr= {"A","B","C"};
		int[][] arr1= {{1,2},{3,4}};
		System.out.println(arr);
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(arr1));
		System.out.println(arr.length);
		int[] a1= {1,2,3,4};
		
		
	}

}
