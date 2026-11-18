package com.oops;

public interface Payments {
	
	void makepayment();
	default void displayMessege() {
		System.out.println("Payment has successfully completed...");
	}
}
