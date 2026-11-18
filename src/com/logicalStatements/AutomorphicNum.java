package com.logicalStatements;

import java.util.Scanner;

public class AutomorphicNum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		if (isAutomorphic(n)) {
			System.out.println(n + " is a Automorphic number");
		} else
			System.out.println(n + " is not a Automorphic number");
	}

	static boolean isAutomorphic(int n) {//n=25
		boolean status = false;
		int n1 = n*n;//25*25=625
		int temp=n;
		int divisor=1; 
		while (n > 0) {//n=25>0->n=2>0
			divisor=divisor*10;//1*10=10->10*10=100
			n= n / 10;//25->2
			
		}
		
		if (n1%divisor== temp) {
			System.out.println("square of "+temp+":"+n1);
			status = true;
		}
		return status;
	}

}
