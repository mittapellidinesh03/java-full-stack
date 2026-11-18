package com.oops;

import java.util.Scanner;

public class PersonalLoan extends Loan {
	static Scanner sc = new Scanner(System.in);
	 public void hello() {
		System.out.println("Hello Method Called from child class..");
	}
      void getPersonalLoanInfo() {
    	  System.out.println("Personal Loan Doc Info Received..");
      }
	public static void main(String[] args) {
		System.out.println("Welcome To Vcube Personal Loan Banking ");
		//child Object and Child Reference we can call both child and parent functionalities
		PersonalLoan pl = new PersonalLoan();
		//parent object & parent reference.. we call only parent class functionalities only 
		Loan l = new Loan(); 
		//child object and parent reference this will consider as upcasting and we can call only parent functionalities
		Loan l1=new PersonalLoan();
		l1.getEmployeeAge();
		l1.hello();
		double salary = pl.getEmployeeSalary();
		int cibil = pl.getCibilScore();
		if (salary >= 100000.00 && cibil >= 300 && cibil <= 900) {
			System.out.println("Good to know lets starts the remaining process");
			if (pl.isAadharValid() && pl.isPanValid() && pl.isPhoneValid()) {
				System.out.println("Congratulations!!.. Your Personal Loan got approved..");
				System.out.println("Personal Loan Rate Of Intrest:" + pl.getROI());
				pl.getPersonalLoanInfo();
			} else {
				System.out.println("Something went Wrong with your Personal Data");
			}
		} else {
			System.out.println("Your Loan got Rejected.. please try again later");
		}

	}
}
