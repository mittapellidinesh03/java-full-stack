package com.logicalStatements;

import java.util.Scanner;

public class NeonNumber {
	 static int isNeon(int n) {
		 n=n*n;
		 int r=0;
		 int sum=0;
		 while(n>0) {
			 r=n%10;
			 n=n/10;
			 sum=sum+r;
		 }
		 return sum;
	 }
	public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n =sc.nextInt();
        int result=isNeon(n);
        if(result==n)
        System.out.println(n+" is a Neon number");
        else
        	System.out.println(n+" is not a Neon number");
	}

}
