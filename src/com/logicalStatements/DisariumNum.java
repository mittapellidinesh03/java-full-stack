package com.logicalStatements;

import java.util.Scanner;

public class DisariumNum {
	static boolean isDisarium(int n) {
		boolean status = false;
		int r = 0;
		int sum = 0;
		int temp = n;
		int count = 0;
		int n1=n;
		while(n1>0)
		{
			n1=n1/10;
			count++;
		}
		
		while (n > 0) {
			r = n % 10;// 135->5->3->1
			n = n / 10;// 135->13->1
			
			sum = (int) (sum + Math.pow(r, count));
			count--;
		
		}

		if (sum == temp) {
		
			status = true;
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		if (isDisarium(n)) {
			System.out.println(n + " is a Disarium number");
		} else
			System.out.println(n + " is not a Disarium number");
	}

}
