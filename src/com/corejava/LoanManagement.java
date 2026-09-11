package com.corejava;

import java.util.Scanner;

public class LoanManagement {
	String customerName;
	double loanAmount;
	double intrestRate;
	int loanTenure;

	double calIntrest(double loanAMount, double intrestRate, int loanTenure) {
		double SI = (loanAMount + intrestRate + loanTenure) / 100;
		return SI;
	}

	double Total(double SI) {
		double total = loanAmount + SI;
		return total;
	}

	double MonthlyEMI(double total, int loanTenure) {
		double months = loanTenure * 12.0;
		double r = total / months;
		return r;
	}

	void loanSummary(String customerName, double loanAmount, double intrestRate, int loanTenure) {
		double intrest = calIntrest(loanAmount, intrestRate, loanTenure);
		double total = Total(intrest);
		double EMI = MonthlyEMI(total, loanTenure);
		System.out.println("customerName:" + customerName);
		System.out.println("intrest:" + intrest);
		System.out.println("total:" + total);
		System.out.println("EMI:" + EMI);

	}

	public static void main(String[] args) {
		LoanManagement lm1 = new LoanManagement();
		System.out.println("LoanManagement");
		System.out.println("******************************");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Name:");
		lm1.customerName = sc.next();
		System.out.println("Enter Loan Amount:");
		lm1.loanAmount = sc.nextDouble();
		System.out.println("Enter Intrest:");
		lm1.intrestRate = sc.nextDouble();
		System.out.println("Enter your loanTenure:");
		lm1.loanTenure = sc.nextInt();
		lm1.loanSummary(lm1.customerName, lm1.loanAmount, lm1.intrestRate, lm1.loanTenure);
	}

}
