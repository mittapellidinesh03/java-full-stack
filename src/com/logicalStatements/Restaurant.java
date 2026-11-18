package com.logicalStatements;

import java.util.Scanner;

public class Restaurant {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("****WELCOME TO PALLETOORU RESTAURANT****");
		double StartersPrice = 0;
		double BreakfastPrice = 0;
		double BiryaniPrice = 0;
		double dessertsPrice = 0;	
		String yn = " ";
		do {
			System.out.println("100-Starters");
			System.out.println("200-Breakfast");
			System.out.println("300-Biryani");
			System.out.println("400-desserts");
			System.out.println("Enter a Category:");
			int ctg = sc.nextInt();
			switch (ctg) {
			case 100 -> {
				String syn = " ";
				do {
					System.out.println("1-GobiManchuria ->150rs");
					System.out.println("2-panipuri ->120rs");
					System.out.println("3-chicken65 ->180rs");
					System.out.println("4-paneerThikka->170rs");
					System.out.println("Enter a Starter Item:");
					int item = sc.nextInt();
					switch (item) {
					case 1 -> {
						System.out.println("rate of gobimanchuria is 150");
						System.out.println("Enter Quantity:");
						double quantity = sc.nextDouble();
						double gobiPrice = 150;
						double TotalGobiPrice = gobiPrice * quantity;
						double GST=(TotalGobiPrice*5)/100;
						System.out.println("Total gobimanchuria price:" + (TotalGobiPrice+GST));
						StartersPrice = TotalGobiPrice + GST+ StartersPrice;
					}
					case 2 -> {
						System.out.println(" rate of panipuri is 120");
						System.out.println("Enter Quantity:");
						double quantity = sc.nextDouble();
						double paniPrice = 120;
						double Totalpaniprice = paniPrice * quantity;
						double GST=(Totalpaniprice*5)/100;
						System.out.println("Total panipuri price:" + (Totalpaniprice+GST));
						StartersPrice = Totalpaniprice + StartersPrice+GST;
					}
					case 3 -> {
						System.out.println(" rate of chicken65 is 180");
						System.out.println("Enter Quantity:");
						double quantity = sc.nextDouble();
						double chickPrice = 180;
						double Totalchickprice = chickPrice * quantity;
						double GST=(Totalchickprice*5)/100;
						System.out.println("Total chicken65 price:" + (Totalchickprice+GST));
						StartersPrice = Totalchickprice + StartersPrice+GST;
					}
					case 4 -> {
						System.out.println(" rate of pannerThikka is 170");
						System.out.println("Enter Quantity:");
						double quantity = sc.nextDouble();
						double pannerPrice = 170;
						double Totalpannerprice = pannerPrice * quantity;
						double GST=(Totalpannerprice*5)/100;
						System.out.println("Total pannerThikka price:" + (Totalpannerprice+GST));
						StartersPrice = Totalpannerprice + StartersPrice+GST;
					}
					default -> System.out.println("Entered Starter is not Available");

					}
					System.out.println("Do you want to continue with Starters click Y or for exit click N");
					syn = sc.next();
				} while (syn.equalsIgnoreCase("Y"));
				System.out.println("Exit From Starters..");
				System.out.println("Total StarterPrice + 5% GST is:" + StartersPrice);
			}
			case 200 -> {
				String bfyn = "";
				do {
					System.out.println("1-idly -> 50 rs");
					System.out.println("2-dosa ->60 rs");
					System.out.println("3-puri->50 rs");
					System.out.println("4-vada ->70 rs");
					System.out.println("Enter a breakfast Item:");
					int bf = sc.nextInt();
					switch (bf) {
					case 1 -> {
						System.out.println("rate of idly is 50 rs");
						System.out.println("Enter Quantity:");
						double quantity = sc.nextDouble();
						double idlyprice = 50;
						double Totalidlyprice = idlyprice * quantity;
						double GST=(Totalidlyprice*5)/100;
						System.out.println("Total idly price:" +(Totalidlyprice+GST));
						BreakfastPrice = Totalidlyprice + BreakfastPrice+GST;
					}
					case 2 -> {
						System.out.println("rate of dosa is 60 rs");
						System.out.println("Enter Quantity:");
						double quantity = sc.nextDouble();
						double dosaprice = 60;
						double TotalDosaprice = dosaprice * quantity;
						double GST=(TotalDosaprice*5)/100;
						System.out.println("Total dosa price:" + (GST+TotalDosaprice));
						BreakfastPrice = TotalDosaprice + BreakfastPrice+GST;
					}
					case 3 -> {
						System.out.println("rate of puri is 50 rs");
						System.out.println("Enter Quantity:");
						double quantity = sc.nextDouble();
						double puriprice = 50;
						double Totalpuriprice = puriprice * quantity;
						double GST=(Totalpuriprice*5)/100;
						System.out.println("Total puri price:" + (Totalpuriprice+GST));
						BreakfastPrice = Totalpuriprice + BreakfastPrice+GST;
					}
					case 4 -> {
						System.out.println("rate of vada is 70 rs");
						System.out.println("Enter Quantity:");
						double quantity = sc.nextDouble();
						double vadaprice = 70;
						double Totalvadaprice = vadaprice * quantity;
						double GST=(Totalvadaprice*5)/100;
						System.out.println("Total vada price :" + (Totalvadaprice+GST));
						BreakfastPrice = Totalvadaprice + BreakfastPrice+GST;
					}
					default -> System.out.println("Entered Breakfast is not Available..");
					}
					System.out.println("Do you want to continue with Breakfast click Y or for exit click N");
					bfyn = sc.next();
				} while (bfyn.equalsIgnoreCase("Y"));
				System.out.println("Exit From Breakfast..");
				System.out.println("Total BreakFastPrice + 5% GST is:" + BreakfastPrice);
			}
			case 300 -> {
				String byn = "";
				do {
					System.out.println("1-chickenBiryani ->250rs");
					System.out.println("2-muttonBiryani->350 rs");
					System.out.println("3-vegBiryani-> 200 rs");
					System.out.println("4-eggBiryani->220 rs");
					System.out.println("Enter a Biryani Item: ");
					int b = sc.nextInt();
					switch (b) {
					case 1 -> {
						System.out.println("Rate of chickenBiryani is 250 rs");
						System.out.println("Enter Quantity:");
						double quantity = sc.nextDouble();
						double Chibprice = 250;
						double TotalChibprice = Chibprice * quantity;
						double GST=(TotalChibprice*10)/100;
						System.out.println("Total chikenBiryani price:" + (TotalChibprice+GST));
						BiryaniPrice = BiryaniPrice + TotalChibprice+GST;
					}
					case 2 -> {
						System.out.println("Rate of muttonBiryani is 350 rs");
						System.out.println("Enter Quantity:");
						double quantity = sc.nextDouble();
						double muttbprice = 350;
						double Totalmuttbprice = muttbprice * quantity;
						double GST=(Totalmuttbprice*10)/100;
						System.out.println("Total muttonBiryani price:" + (GST+Totalmuttbprice));
						BiryaniPrice = BiryaniPrice + Totalmuttbprice+GST;
					}
					case 3 -> {
						System.out.println("Rate of vegBiryani is 200 rs");
						System.out.println("Enter Quantity:");
						double quantity = sc.nextDouble();
						double vegbprice = 200;
						double Totalvegbprice = vegbprice * quantity;
						double GST=(Totalvegbprice*10)/100;
						System.out.println("Total vegBiryani price:" + (GST+Totalvegbprice));
						BiryaniPrice = BiryaniPrice + Totalvegbprice+GST;
					}
					case 4 -> {
						System.out.println("Rate of eggBiryani is 220 rs");
						System.out.println("Enter Quantity:");
						double quantity = sc.nextDouble();
						double eggbprice = 220;
						double Totaleggbprice = eggbprice * quantity;
						double GST=(Totaleggbprice*10)/100;
						System.out.println("Total eggBiryani price:" + (Totaleggbprice+GST));
						BiryaniPrice = BiryaniPrice + Totaleggbprice+GST;
					}
					default -> System.out.println("Entered Biryani Item is Not Available");
					}
					System.out.println("you want to continue Biryani click Y or for Exit N");
					byn = sc.next();

				} while (byn.equalsIgnoreCase("Y"));
				System.out.println("Exit From Biryani..");
				System.out.println("Total BiryaniPrice + 10% GST is:" + BiryaniPrice);
			}
			case 400 -> {
				String dyn = "";
				do {
					System.out.println("1-icecream ->80rs");
					System.out.println("2-gulabJamun->100rs");
					System.out.println("3-Brownie->120");
					System.out.println("enter a Dessert item:");
					int d = sc.nextInt();
					switch (d) {
					case 1 -> {
						System.out.println("Rate of icecream is 80rs");
						System.out.println("Enter Quantity:");
						double quantity = sc.nextDouble();
						double iceprice = 80;
						double Totaliceprice = iceprice * quantity;
						double GST=(Totaliceprice*8)/100;
						System.out.println("Total icecream price:" + (GST+Totaliceprice));
						dessertsPrice = Totaliceprice + dessertsPrice+GST;
					}
					case 2 -> {
						System.out.println("Rate of gulabjamun is 100rs");
						System.out.println("Enter Quantity:");
						double quantity = sc.nextDouble();
						double gulprice = 100;
						double Totalgulprice = gulprice * quantity;
						double GST=(Totalgulprice*8)/100;
						System.out.println("Total gulabjamun price:" + (GST+Totalgulprice));
						dessertsPrice = Totalgulprice + dessertsPrice+GST;
					}
					case 3 -> {
						System.out.println("Rate of brownie is 120rs");
						System.out.println("Enter Quantity:");
						double quantity = sc.nextDouble();
						double broprice = 120;
						double Totalbroprice = broprice * quantity;
						double GST=(Totalbroprice*8)/100;
						System.out.println("Total brownie price:" + (GST+Totalbroprice));
						dessertsPrice = Totalbroprice + dessertsPrice+GST;
					}
					default -> System.out.println("Entered Dessert is not Available..");
					}
					System.out.println("you want to continue Desserts click Y or for Exit N");
					dyn = sc.next();

				} while (dyn.equalsIgnoreCase("Y"));
				System.out.println("Exit For Desserts");
				System.out.println("Total DessertPrice + 8% GST is :" + dessertsPrice);
			}
			default -> System.out.println("Entered Category is not available..");
			}
			System.out.println("you want to continue categories click Y or for Exit N");
			yn = sc.next();

		} while (yn.equalsIgnoreCase("Y"));
		System.out.println("Exit for this category..");
		System.out.println("Total Food price:" + (StartersPrice + BreakfastPrice +BiryaniPrice + dessertsPrice));
		sc.close();
	}
}
