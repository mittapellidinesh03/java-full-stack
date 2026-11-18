package com.logicalStatements;

import java.util.Scanner;

public class LoopsDemo5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int count = 0;
		int sum = 0;
		int i=1;
		while (count < n) {
			boolean status = false;
			for ( i = 1; i < n; i++) {
				if (n % i == 0) {
					status = false;
				} else if (i < 2)
					status = false;
				else
					status = true;
			
			if(status) {
				sum=sum+i;
			}
			
			}
		}
		System.out.println(i);
	}

}
