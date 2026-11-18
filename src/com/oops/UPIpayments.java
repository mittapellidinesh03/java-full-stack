package com.oops;

public class UPIpayments implements Payments {

	@Override
	public void makepayment() {
		String upiId="abg13454@ybl";
		System.out.println("UPI transaction has been completed by upiId:"+upiId);
	}
	@Override
	public void displayMessege() {
		System.out.println("UPI Payment has successfully completed...");
	}

}
