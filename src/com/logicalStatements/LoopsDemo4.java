package com.logicalStatements;

public class LoopsDemo4 {

	public static void main(String[] args) {
		//sum of prime numbers within the range
		int start = 01;
		int end = 20;
		int sum = 0;
		System.out.println("prime numbers 1 to 20 are:");
		for (int n = start; n <= end; n++) {
			int count = 0;
			for (int i = 1; i <= n; i++) {
				if (n % i == 0) {
					count++;
				}
			}
			if (count == 2) {
				sum = sum + n;
				System.out.print("+" + n);
			}
		}
		System.out.println("=" + sum);
		// int n = 60;
		// for (int i = 2; i <= n; i++) {
		// if (n % i == 0) {
		// System.out.print(i+" ");

		// while (n % i == 0)
		// n = n / i;
		// }
		// }

		int x = 1;
		int count = 0;

		for (int i = 2;count<x; i++) {
			if (isprime(i))
				count++;

			if (count == x) {
				System.out.println(i);
			}
		}
	}

	static boolean isprime(int n) {
		if (n < 2)
			return false;
		for (int i = 2; i < n; i++) {
			if (n % i == 0)
				return false;
		}
		return true;
	}
}
