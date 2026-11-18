package com.logicalStatements;

import java.util.Scanner;

public class Factorial {
	static long factorial(int s) {
		long fact = 1;
		for (int i = s; i >= 1; i--) {
			fact = fact * i;
		}
		return fact;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int n = sc.nextInt();
		long x = factorial(n);
		System.out.println(x);

	}

}
