package com.logicalStatements;

import java.util.Scanner;

public class BikeRental {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number of customers:");
		int c = sc.nextInt();
		double totalIncome=0;
		int price = 0;
	
		for (int i = 1; i <= c; i++) {
			System.out.println("Enter a number of Bikes to Rent for customer "+i+" :");
			int bikes = sc.nextInt();
            int bikeCount=1;
        	int customerBill=0;
			while (bikeCount<=bikes) {
				System.out.println("Enter number of Hours for bike "+bikeCount+" :");
				int hours = sc.nextInt();
				price = hours * 50;
				if (hours == 5) {
					int discount = (10 * price) / 100;
					price =(price - discount);
					System.out.println("price of "+bikes+" bikes per 5 hours + discount:" + price);
				}
				customerBill=customerBill+price;
				bikeCount++;
			}
		System.out.println("customer Bill:"+customerBill);
		totalIncome=totalIncome+customerBill;
		}
		System.out.println("total Income for the day "+totalIncome);
	}
}
