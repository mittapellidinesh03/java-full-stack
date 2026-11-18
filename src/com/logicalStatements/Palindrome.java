package com.logicalStatements;

import java.util.Scanner;

public class Palindrome {

	static int isreverse(int n) {
		int r = 0;
		int rev = 0;
		// n=4567
		while (n > 0) {
			r = n % 10;// 7->6->5->4
			n = n / 10;// 456->45->4->0
			rev = rev * 10 + r;// 76->765->7654
		}
		return rev;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		int result = isreverse(n);
		System.out.println("reverse of number is:"+result);
		if(result==n) {
			System.out.println(n+" is a palindrome");
		} else {
		System.out.println(n+" is not a palindrome");
		}
	}
}