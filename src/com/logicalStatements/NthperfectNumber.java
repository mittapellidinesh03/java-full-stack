package com.logicalStatements;

import java.util.Scanner;

public class NthperfectNumber {
	static boolean isperfect(int num) {
		int sum = 0;
		if (num < 2) {
			return false;
		}
		for (int i = 1; i < num; i++) {
			if (num % i == 0) {
				sum = sum + i;
			}
		}
		return sum == num;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a nth number to get nth perfect number:");
		int n = sc.nextInt();
		int count = 0;
		int num = 1;

		while (count < n) {

			if (isperfect(num)) {
				count++;
				if (count == n) {
					System.out.println(num);
				} 
			}
			num++;
		} 
	}
}
