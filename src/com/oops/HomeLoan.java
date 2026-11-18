package com.oops;

public class HomeLoan extends Loan {
	void gethomeLoanInfo() {
		System.out.println("Home Loan Doc Info Received ");
	}
	public static void main(String[] args) {
		HomeLoan hl = new HomeLoan();
	
		if (hl.getEmployeeSalary() >= 60000 && hl.getCibilScore() > 300 && hl.getCibilScore() <= 900) {
			System.out.println("Good to know lets starts the remaining process");
			if (hl.isAadharValid() && hl.isPanValid() && hl.isPhoneValid()) {
				System.out.println("Congratulations!!.. Your Personal Loan got approved..");
				System.out.println("Personal Loan Rate Of Intrest:" + hl.getROI());
				hl.gethomeLoanInfo();
			} else {
				System.out.println("Something went Wrong with your Personal Data");
			}
		} else {
			System.out.println("Your Loan got Rejected.. please try again later");
		}

	}

}
