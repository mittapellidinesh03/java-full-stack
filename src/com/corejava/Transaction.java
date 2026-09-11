package com.corejava;

import java.util.Scanner;

public class Transaction {
	static double balance = 100000;

	static void showbalance() {
		System.out.println("Your Bank Balance:" + balance);
		System.out.println("THANK YOU****");
	}

	static void deposit(double amount) {
		balance = balance + amount;
		showbalance();
	}

	static void withDraw(double amount) {
		balance = balance - amount;
		showbalance();
	}

	public static void main(String[] args) {
		
		System.out.println("Welcome to SBI Bank");
		Scanner sc = new Scanner(System.in);
		System.out.println("Deposit amount:");
		double amount = sc.nextDouble();
		deposit(amount);
		System.out.println("WithDraw Amount:");
		double amount1 = sc.nextDouble();
		withDraw(amount1);
		
	}

}
