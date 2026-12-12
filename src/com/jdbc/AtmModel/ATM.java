package com.jdbc.AtmModel;

public class ATM {
	private int AccountNo;
	private String AccountHolder;
	private int Pin;
	private double Balance;

	public int getAccountNo() {
		return AccountNo;
	}

	public void setAccountNo(int accountNo) {
		AccountNo = accountNo;
	}

	public String getAccountHolder() {
		return AccountHolder;
	}

	public void setAccountHolder(String accountHolder) {
		AccountHolder = accountHolder;
	}

	public int getPin() {
		return Pin;
	}

	public void setPin(int pin) {
		Pin = pin;
	}

	public double getBalance() {
		return Balance;
	}

	public void setBalance(double balance) {
		Balance = balance;
	}

	@Override
	public String toString() {

		return AccountNo + ":" + AccountHolder + ":" + Pin + ":" + Balance;
	}
}
