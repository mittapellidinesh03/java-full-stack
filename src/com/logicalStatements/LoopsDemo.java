package com.logicalStatements;

import java.util.Scanner;

public class LoopsDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int i=1;
	for(;i<=20;i=i+1) {
		System.out.print(i+" ");
	}
	int j=0;
	System.out.println();
	for(;j<=50;j=j+2) {
		
		System.out.print(j+" ");
	}
		int k=0;
		for(;k<=50;k++) {
			if(k%3==0 && k%5==0) {
				System.out.println(k);
			}
		}
		System.out.println("********************");
		
		System.out.println("Enter a Number:");
		int n=sc.nextInt();
		factors(n);
		System.out.println("********************");
		boolean status= isPerfect(n);
		if(status) 
			System.out.println("Given number is Perfect number");
		else
			System.out.println("GIven number is not Perfect Number");
	}
	static boolean isPerfect(int n) {
		boolean status =false;
		int sum=0;
		int i=1;
		for(;i<=n/2;i++) {
			if(n%i==0)
				sum=sum+i;
			}
		if(sum==n)
			status=true;
			return status;
	}
	 static void factors(int n){
	for(int i=1;i<=n/2;i++) {
		if(n%i==0) {
			System.out.println(i+" ");
		}
	}
	 }
	
}
