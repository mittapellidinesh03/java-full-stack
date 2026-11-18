package com.logicalStatements;

import java.util.Scanner;

public class PrimeNumInRange {
	static boolean isPrime(int n) {
		if (n < 2)
			return false;
		for (int i = 2; i < n; i++) {
			if (n % i == 0)
				return false;
		}
		return true;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a starting number:");
		int start = sc.nextInt();
		System.out.println("enter a starting number:");
		int end = sc.nextInt();

		// finding prime numbers using 'break'...
		for (int i = start; i < end; i++) {
			if (isPrime(i)) {
				System.out.println("lowest Prime number:" + i);
				break;
			}
		}
		for (int i = end; i > start; i--) {
			if (isPrime(i)) {
				System.out.println("highest prime number:" + i);
				break;
			}

		}
		System.out.println("*********************************");
		// finding prime numbers using 'count'...
		for (int i = start; i < end; i++) {
			int count = 0;
			if (isPrime(i)) {
				count++;
			}
			if (count == 1) {
				System.out.println(i);
				break;
			}
		}

		for (int i = end; i >= start; i--) {
			int count = 0;
			if (isPrime(i)) {
				count++;
			}
			if (count == 1) {
				System.out.println(i);
				break;
			}
		}
	}
}
