package com.logicalStatements;

import java.util.Scanner;

public class SumOfDigits {
	static int isreverse(int n) {
		int r = 0;
		int c = 1;
		int sum = 0;

		while (n > 0) { // sum of digits at even places in number
			    // n=4567
			r = n % 10;// 7->6->5->4
			n = n / 10;// ->4567->456->45->4
			if (c % 2 == 0) {
				sum = sum + r;
			} c++;
		}
		return sum;

	}
	static int sumOfDigits(int n)  { // sum of digits in number
		int r=0;
		int sum=0;
		while(n>0) {
			r=n%10;
			n=n/10;
			sum=sum+r;
		}
		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		int result = isreverse(n);
		System.out.println(result);
		int status=sumOfDigits(n);
		System.out.println("sum of Digits of number is:"+status);
	}

}
