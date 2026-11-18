package com.logicalStatements;

import java.util.Scanner;

public class NthPrimeNumber {
static boolean isPrime(int num)
{
	boolean status=true;
    if(num<2)
  	  return false;
    for(int i=2;i<num;i++) {
    if(num%i==0)
  	  return false;
}
    return status;
}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a nth number to get nth prime number:");
		int n = sc.nextInt();
		int count = 0;
		int number = 1;
		while (count < n) {

			if (isPrime(number)) {
				count++;
				if (count == n)
					System.out.println(n+"th prime number is "+number);
			} number++;
		}
	}

}
