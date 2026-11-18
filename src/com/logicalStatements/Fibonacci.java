package com.logicalStatements;

import java.util.Scanner;

public class Fibonacci {
	static boolean isFibonacci(int n) {
		int a = 0;
		int b = 1;
		boolean found = false;
		for (int i = 1; a <= n; i++) {
			int c = a + b;
			a = b;
			b = c;

			if (a == n) {
				found = true;
			}
		}
		return found;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();

		if (isFibonacci(n)) {

			System.out.println(n + " is a Fibonacci number");
		} else
			System.out.println(n + " is not a Fibonacci number");
		System.out.println("Enter a Fibonacci number");
		int num = sc.nextInt();
		int x = 0;
		int y = 1;
		for (int i = 1; x <num; i++) {
			
			int z = x + y;
			x = y;
			y = z;
			System.out.print(x + " ");
		}
	}

}
