package com.logicalStatements;

import java.util.Scanner;

public class LoopsDemo3 {

	static boolean isprime(int n) {
		if (n < 2)
			return false;
		for (int i = 2; i<n; i++) {
			
			if (n % i == 0) {
				return false;
			}

		}
		return true;
	}

	static void primeFactor(int n) {
		
		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				if (isprime(i)) {
					System.out.println(i + " ");
				}
			}
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to get number of prime numbers:");
		int n = sc.nextInt();
				primeFactor(n);
		}
	}

