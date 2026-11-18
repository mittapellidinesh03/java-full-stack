package com.logicalStatements;

import java.util.Scanner;

public class HappyNumber {
	static boolean isHappy(int n) {
		boolean status= false;
		while (n != 1 && n != 4) {
			int r = 0;
			int sum = 0;

			while (n > 0) {
				r = n % 10;
				n = n / 10;
				sum = sum + r * r;
			}
			n=sum;
		}
		if(n==1) {
			status= true;
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		if (isHappy(n)) {
			System.out.println(n + " is a happy number");
		} else
			System.out.println(n + " is not a happy number");
	}

}
