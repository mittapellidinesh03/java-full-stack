package com.logicalStatements;

import java.util.Scanner;

public class LoopsDemo1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number: ");
		int n = sc.nextInt();
		int sum = 0;
		boolean result = false;
		for (int i = 1; i <= n / 2; i++) {

			if (n % i == 0) {
				System.out.print(i+" ");
				sum = sum + i;
			}
		}
		if (sum == n) {
			result = true;
		}
		System.out.println();
		if (result) {
			System.out.println(n + " is a Perfect Number");
		} else
			System.out.println(n + " is  Not a Perfect Number");
		sc.close();
	}

}
