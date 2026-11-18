package com.logicalStatements;

import java.util.Scanner;

public class MagicNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int n = sc.nextInt();
		boolean status = isMagic(n);
		if (status)
			System.out.println(n + " is a Magic Number");
		else
			System.out.println(n + " is not Magic Number");
	}

	static boolean isMagic(int n) {
		boolean status = false;


		while (n > 9) {  //172
			int sum = 0;
			while (n > 0) {

				int r = n % 10;//172%10->17->7->1
				n = n / 10;
				sum = sum + r;//0+2+7+1=10
				
			}
			n = sum;
		}
		if (n == 1) {
			status = true;
		}
		return status;
	}

}
