package com.oops;

import java.util.Scanner;

public class Loan implements LoanInterface {
	public void hello() {
		System.out.println("Hello Method Called from Parent class..");
	}
   static Scanner sc= new Scanner(System.in);
   public double getEmployeeSalary() {
		System.out.println("Enter your salary:");
		double salary = sc.nextDouble();
		return salary;
	}

	public int getEmployeeAge() {
		System.out.println("Enter your age:");
		int age = sc.nextInt();
		return age;
	}

	public int getCibilScore() {
		System.out.println("Enter Cibil Score:");
		int cibil = sc.nextInt();
		return cibil;
	}

	public double getROI() {
		double roi = 0;
		int cibil = getCibilScore();
		if (cibil > 800 && cibil <= 900) {
			System.out.println("Excellent..Strong credit profile, best loan terms");
			roi = 9.0;
		} else if (cibil > 770 && cibil <= 800) {
			System.out.println("Very Good.. High Approval chances,competitive rates");
			roi = 9.5;
		} else if (cibil > 700 && cibil <= 760) {
			System.out.println("Good.. Eligible with decent terms");
		} else if (cibil > 600 && cibil <= 700) {
			System.out.println("Average..May get loans with Higher Intrests");
			roi = 12.0;
		} else if (cibil > 300 && cibil <= 600) {
			System.out.println("Poor...High risk, loan applications may reject");
			roi = 15.0;
		} else {
			System.out.println("Invalid Entry...");
		}
		return roi;
	}
   public 	boolean isAadharValid() {
		System.out.println("Enter your 12 - digit Aadhar Number:");
		String aadhar = sc.next();
		boolean aadharStatus = aadhar.matches("[2-9]{1}[0-9]{11}");
		return aadharStatus;
	}
	public boolean isPanValid() {
		System.out.println("Enter your 10 - digit Pan card Number:");
		String pan = sc.next();
		boolean panStatus = pan.matches("[A-Z]{5}[0-9]{4}[A-z]{1}"); // ABCDE1234A
		return panStatus;
	}
	public boolean isPhoneValid() {
		System.out.println("Enter your 10 - digit Phone Number:");
		String phone = sc.next();
		boolean phoneStatus = phone.matches("[6-9]{1}[0-9]{9}");
		return phoneStatus;
	}
}

