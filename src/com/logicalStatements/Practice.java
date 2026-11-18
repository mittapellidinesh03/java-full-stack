package com.logicalStatements;

import java.util.Scanner;

import com.mysql.cj.jdbc.ha.BalanceStrategy;

public class Practice {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter holder Name:");
		String name=sc.next();
		System.out.println("enter your pin:");
		int pin = sc.nextInt();
		if(pin==1234) {
			int balance=5000;
           if(balance>=500) {
        	   System.out.println("active");
        	   System.out.println("enter your balance:");
        	   float bal=sc.nextFloat();
        	   if(bal <=5000) {
        		   System.out.println("enter amount to withdraw:");
        		   float amount=sc.nextFloat();
        		   float withdraw=bal-amount;
        		   System.out.println(withdraw);
        	   }
           } else {
        	   System.out.println("Inactive");
           }
		} else {
			System.out.println("Invalid PIN");
		}
		
	}

}
