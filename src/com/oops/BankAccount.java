package com.oops;

public class BankAccount {
	private String AccountHolder;
	private double Balance;

	public String getAccountHolder() {
		return AccountHolder;
	}

	public void setAccountHolder(String accountHolder) {
		AccountHolder = accountHolder;
	}

	public double getBalance() {
		return Balance;
	}

	public void setBalance(double balance) {
		Balance = balance;
	}


	public static void main(String args[]) {
	 BankAccount b = new BankAccount();
	 b.setAccountHolder("Manoj");
	 b.setBalance(123456);
	 System.out.println(b.getAccountHolder());
	 System.out.println(b.getBalance());
	    
	}
}
