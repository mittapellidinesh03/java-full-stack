package com.oops;

import java.util.Scanner;

class Payment {
	static Scanner sc = new Scanner(System.in);
	String Customername;
	double amount;

	void makePayment() {
		System.out.println("Payment Processing....");
	}

	public Payment(String customername, double amount) {
		Customername = customername;
		this.amount = amount;
	}

}

class UPIpayment extends Payment {
	String upi;
	public UPIpayment(String customername, double amount,String upi) {
		super(customername, amount);
		this.upi=upi;
	
	}
	void makePayment() {
		System.out.println("Enter your UPI ID:");
		String upi = sc.next();
		if (upi.contains("@")) {
			System.out.println("UPI payment Successful");
			System.out.println("UPI ID Valid");
			System.out.println("Customer:"+Customername);
			System.out.println("Amount Paid:"+amount);
		} else {
			System.out.println("UPI ID INVALID");
		}

	}
}

class CardPayment extends Payment {      //789---- // 12345678798
	  String card;
	  String  cvv;
	public CardPayment(String customername, double amount,String card,String cvv) {
		super(customername, amount);
		this.card=card;
		this.cvv=cvv;
	}

	void makePayment() {
		System.out.println("Enter Your Card Number");
		String card= sc.next();
		if(card.length() == 16 && cvv.length() ==3) {
			System.out.println("your Card validate successfully");
			System.out.println("Customer:"+Customername);
			System.out.println("Amount:"+amount);
		} else {
			System.out.println("Invalid card number or cvv");
		}

	}
}

class CashPayment extends Payment {
	double cash;
	public CashPayment(String customername, double amount, double cash) {
		super(customername, amount);
	}

	void makePayment() {
		System.out.println("Enter your amount:");
		double amount=sc.nextDouble();
		if(cash>=amount) {
			double balance=cash-amount;
			System.out.println("Your cash is suffient and payment succesul");
			System.out.println("Customername:"+Customername);
			System.out.println("Amount:"+amount);
			System.out.println("Remaining Balance:"+balance);
		}

	}
}

public class Paymentclass {

	public static void main(String[] args) {
     UPIpayment u = new UPIpayment("Dinesh", 1000000,"123653avs@ybl");
     CardPayment c= new CardPayment("Dinesh",16000,"6453744693520934","123");
     CashPayment p = new CashPayment("Dinesh",16500,32600);
     u.makePayment();
     c.makePayment();
     p.makePayment();
		
	}

}
