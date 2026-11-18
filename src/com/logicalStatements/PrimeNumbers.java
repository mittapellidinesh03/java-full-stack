package com.logicalStatements;

import java.util.Scanner;

public class PrimeNumbers {
	static boolean isPrime(int x) {
		boolean status = true;
		if (x < 2)
			return false;
		for (int i = 2; i < x; i++) {
			if (x % i == 0)
				return false;
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number which number of prime number you want:");
		int n = sc.nextInt();
		int count = 0;
		for (int num = 2; count < n; num++) {
			if (isPrime(num))
				count++;
			if (count == n)
				System.out.println(n + "th prime number = " + num);
		}
	}
}