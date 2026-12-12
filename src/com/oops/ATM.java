package com.oops;

public class ATM {
   private long AcccountNo;
   private String AccountHolder;
   private double balance;
   private int pin;
   public ATM(long acccountNo, String accountHolder, double balance, int pin) {
	super();
	AcccountNo = acccountNo;
	AccountHolder = accountHolder;
	this.balance = balance;
	this.pin = pin;
   }
   public long getAcccountNo() {
	return AcccountNo;
   }
   public void setAcccountNo(long acccountNo) {
	AcccountNo = acccountNo;
   }
   public String getAccountHolder() {
	return AccountHolder;
   }
   public void setAccountHolder(String accountHolder) {
	AccountHolder = accountHolder;
   }
   public double getBalance() {
	return balance;
   }
   public void setBalance(double balance) {
	this.balance = balance;
   }
   public int getPin() {
	return pin;
   }
   public void setPin(int pin) {
	this.pin = pin;
   }
   
}
