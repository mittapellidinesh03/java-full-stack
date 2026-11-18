package com.logicalStatements;

import java.util.Scanner;

public class HrInterview {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("what is your Name..?");
		String name = sc.next();
		System.out.println("What is your Age..?");
		double age = sc.nextDouble();
		if (age >= 26) {
			System.out.println("lets,get into more..");
			System.out.println("Do you have any  Backlogs..?");
			double bl = sc.nextDouble();
			if (bl == 0) {
				System.out.println("How much is your CGPA..?");
				float gpa = sc.nextFloat();
				if (gpa >= 7.0) {
					System.out.println("yes,lets continue..");
					System.out.println("Are you fresher Or Experiece..?");
					String exp = sc.next();
					if (exp.equalsIgnoreCase("experience")) {
						System.out.println("How many Years of Experience..?");
						int e = sc.nextInt();
						if (e >= 2) {
							System.out.println("DO you know Java and SQL..?");
							String j = sc.next();
							if (j.equalsIgnoreCase("yes")) {
								System.out.println("Good!continue..");
								System.out.println("How much salary your Expecting..?");
								double sal=sc.nextDouble();
								if(sal<=400000) {
									System.out.println("yeah! we are ok with that..");
									System.out.println("Your Selected..!");
									System.out.println("Congratulations..!");
								} else {
									System.out.println("we cant offer that much salary ");
								}
							} else {
								System.out.println("you doesnt match to our skills");
								System.out.println("You can leave for the Day");
							}
						} else {
							System.out.println("Minimum 2 years experienced candidates only..");
							System.out.println("You can leave for the Day");
						}
					} else {
						System.out.println("Your not matched to our requirements..");
						System.out.println("You can leave for the Day");
					}
				} else {
					System.out.println("Your CGPA is not Eligible..");
					System.out.println("You Can Leave for the Day..!");
				}
			} else {
				System.out.println("You Can Leave for The Day..");
			}
		} else {
			System.out.println("Your not matched to our requirements..");
			System.out.println("You can leave for the Day");
		}
	}
}
