package com.oops;

public class GoldLoan extends Loan {
           void getGoldLoanInfo() {
        	   System.out.println("GoldLoan Info Received");
           }
	public static void main(String[] args) {
		GoldLoan gl=new GoldLoan();
		if (gl.getEmployeeSalary() >= 60000 && gl.getCibilScore() > 300 && gl.getCibilScore() <= 900) {
			System.out.println("Good to know lets starts the remaining process");
			if (gl.isAadharValid() && gl.isPanValid() && gl.isPhoneValid()) {
				System.out.println("Congratulations!!.. Your Personal Loan got approved..");
				System.out.println("Personal Loan Rate Of Intrest:" + gl.getROI());
				gl.getGoldLoanInfo();
			} else {
				System.out.println("Something went Wrong with your Personal Data");
			}
		} else {
			System.out.println("Your Loan got Rejected.. please try again later");
		}
	}

}
