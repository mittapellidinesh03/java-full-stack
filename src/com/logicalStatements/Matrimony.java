package com.logicalStatements;

import java.util.Scanner;

public class Matrimony {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("============Matrimony Registration=============");
		System.out.println("Enter your Name:");
		String name = sc.next();
		System.out.println("Enter your age:");
		int age = sc.nextInt();
		
		if (age >= 22 && age<=29) {
			
			System.out.println("enter your gender:");
			String g = sc.next();
			if (g.equalsIgnoreCase("M") || g.equalsIgnoreCase("F")) {
				System.out.println("Enter your Education ");
				String e = sc.next();
				if (e.equalsIgnoreCase("Btech") || e.equalsIgnoreCase("Mtech") || e.equalsIgnoreCase("MBA")) {
					System.out.println("Enter your Assets:");
					 long a= sc.nextLong();
					 System.out.println("Enter your Salary:");
					 long s= sc.nextLong();
					if (a>=50000000 || s>=1200000) {
						System.out.println("enter your sibling:");
						String Sib = sc.next();
						System.out.println("Enter your height:");
						float h = sc.nextFloat();
						if (h >= 5.4 && h<=6.4) {
							System.out.println("enter your weight:");
							double w = sc.nextDouble();
							if (w >= 55 && w < 75) {
								System.out.println("Enter your location:");
								String l = sc.next();
								if (l.equalsIgnoreCase("Telangana") || l.equalsIgnoreCase("Andrapradesh")
										|| l.equalsIgnoreCase("Chennai")) {
									System.out.println("location:" + l);
									System.out.println(name+" your eligible for premium matches...");
								} 
							} else {
								System.out.println("your weight is not eligible..");
							}
						} else {
							System.out.println("your height is not eligible");
						}
					} else {
						System.out.println("your not Eligible as per Assets and salary conditions");
					}
				} else {
					System.out.println(" your Education is not Eligible...");
				}
			} else {
				System.out.println("your gender is not eligible...");
			}
		} else
			System.out.println("Your age is Not eligible ");
		
		sc.close();
	}

}
