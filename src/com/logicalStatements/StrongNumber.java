package com.logicalStatements;

import java.util.Scanner;

public class StrongNumber {
	static int strong(int n) {

		int r = 0;
		int sum = 0;
		while (n > 0) {
			r = n % 10;
			int fact = 1;
			for (int i = 1; i <= r; i++) {
				fact = fact * i;
			}
			sum = sum + fact;
			n = n / 10;
		}
		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		int  result = strong(n);
		if(result== n) {
			System.out.println(n+" is a strong number");
		} else {
			System.out.println(n+" is not a strong number");
		}
	}
}
