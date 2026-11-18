package com.logicalStatements;

import java.util.Scanner;

public class LoopsDemo2 {
	static boolean isPerfect(long num) {
		int sum = 0;
		for (int i = 1; i < num; i++) {

			if (num % i == 0)
				sum = sum + i;
		}
		return sum == num;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		int count = 0;

		for (long num = 1; count < n; num++) {
			if (isPerfect(num)) {
				
			count++;
			}
			if(count==n) {
				System.out.println(num);
			}
		}
	}
}