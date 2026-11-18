package com.oops;

public class BankPayment {

	public static void main(String[] args) {
		UPIpayments upi = new UPIpayments();
		CresditCardPayment cp = new  CresditCardPayment();
		NetBankingPayment nb = new NetBankingPayment();
		upi.makepayment();
		upi.displayMessege();
		cp.makepayment();
		cp.displayMessege();
		nb.makepayment();
		nb.displayMessege();
	}

}
