package com.logicalStatements;

import java.util.Scanner;

public class OnlineVotingSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Age:");
		int age = sc.nextInt();
		if (age >= 18) {
			System.out.println("Enter your Gender ");
			String c = sc.next();
			if (c.equalsIgnoreCase("M") || c.equalsIgnoreCase("F")) {
				System.out.println("Enter Voter Id: ");
				int vId = sc.nextInt();
				System.out.println("CBN");
				System.out.println("PAWANKALYAN");
				System.out.println("YSJAGAN");
				System.out.println("KCR");
				System.out.println("Click one option to Vote");
				String s = sc.next();
				if (s.equals("CBN")) {
					System.out.println("Vote is Captured for CBN");
				} else if (s.equals("PAWANKALYAN")) {
					System.out.println("Vote is Captured for PAWANKALYAN");
				} else if (s.equals("YSJAGAN")) {
					System.out.println("Vote is Captured for YSJAGAN");
				} else if (s.equals("KCR")) {
					System.out.println("Vote is Captured for KCR");
				} else {
					System.out.println("Thanks For Voting to NOTA");
				}
			} else {
				System.out.println(" Not Eligible");
			}
		} else {
			System.out.println("not eligilible");
		}
	}

}
