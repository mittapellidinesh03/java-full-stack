package com.logicalStatements;

import java.util.Scanner;

public class ShoppingMall {

	public static void main(String[] args) {
		System.out.println("****WELCOME TO VCUBE SHOPPPING  MALL****");
		Scanner sc = new Scanner(System.in);
		double menWearPrice = 0;
		double womenWearPrice = 0;
		double kidsWearPrice = 0;
		String yn = "";
		System.out.println("Enter Type of wear:");
		String wear = sc.next();
		switch (wear) {
		case "Men" -> {
			System.out.println("Enter dress Type:");
			String dress = sc.next();
			String myn = "";
			do {

				switch (dress) {
				case "Shirt" -> {
					System.out.println("Shirt price is 500");
					double shirtPrice = 500;
					menWearPrice = shirtPrice + menWearPrice;
				}
				case "pant" -> {
					System.out.println("Shirt price is 700");
					double pantPrice = 700;
					menWearPrice = pantPrice + menWearPrice;
				}
				case "T-Shirt" -> {
					System.out.println("Shirt price is 300");
					double TshirtPrice = 300;
					menWearPrice = TshirtPrice + menWearPrice;
				}
				default -> System.out.println("Entered dress is not there");
				}
				System.out.println("you want continue with Mens Wear click Y or for Exit click N");
				myn = sc.next();
			} while (myn.equalsIgnoreCase("Y"));
			System.out.println("Exit From Mens wear..");
			System.out.println("Menswear Price :" + menWearPrice);
		}
		case "Women" -> {
			System.out.println("Enter dress Type:");
			String dres = sc.next();
			String wyn = "";
			do {
				switch (dres) {
				case "kurti" -> {
					System.out.println("kurti price is 400");
					double kurtiPrice = 400;
					womenWearPrice = kurtiPrice + womenWearPrice;
				}
				case "saree" -> {
					System.out.println("Saree price is 700");
					double sareePrice = 700;
					womenWearPrice = sareePrice + womenWearPrice;
				}
				case "Frock" -> {
					System.out.println("Frock price is 300");
					double FrockPrice = 300;
					womenWearPrice = FrockPrice + womenWearPrice;
				}
				default -> System.out.println("Entered dress is not there");
				}
				System.out.println("you want continue with Mens Wear click Y or for Exit click N");
				wyn = sc.next();
			} while (wyn.equalsIgnoreCase("Y"));
			System.out.println("Exit From Womens wear..");
			System.out.println("Womenswear Price :" + womenWearPrice);
		}

		}
	}
}
