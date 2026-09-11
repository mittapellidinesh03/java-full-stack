package com.corejava;

import java.util.Scanner;

import com.mysql.cj.jdbc.result.UpdatableResultSet;
import com.mysql.cj.protocol.a.authentication.CachingSha2PasswordPlugin;

public class Atm {
	static String bankName = "SBI";
	String customer;
	double balance;
	long accNo;
	static {
		System.out.println("Bank:" + bankName);
	}

	double deposit(double amount) {
		double updatedamount = balance + amount;
		balance = updatedamount;
		System.out.println(updatedamount);

		return updatedamount;
	}

	double withDraw(double amount) {
		double updatedamount2 = balance - amount;
		System.out.println(updatedamount2);
		return updatedamount2;
	}

	void tranfer(Atm b, double amount) {
		this.balance = this.balance - amount;
		b.balance = b.balance + amount;
	}

	double calcIntrest(double intrestRate) {
		return balance * intrestRate / 100;
	}

	public static void main(String[] args) {
		Atm a1 = new Atm();
		Atm a2 = new Atm();
		Scanner sc = new Scanner(System.in);
		a1.accNo = 12345676;
		System.out.println(a1.accNo);
		a1.customer = "sanjay";
		System.out.println(a1.customer);
		a1.balance = 100000;
		System.out.println("enter amount:");
		double am = sc.nextDouble();
		a1.deposit(am);
		System.out.println("enter amount:");
		double am1 = sc.nextDouble();
		a1.withDraw(am1);
		a2.accNo = 123456;
		a2.customer = "krupakar";
		a2.balance = 100000;
		System.out.println("enter tranferAmount:");
		double tranfer = sc.nextDouble();
		a1.tranfer(a2, tranfer);
		System.out.println("after tranfer balance of account1:"+a1.balance);
		System.out.println("after tranfer balance of account2:"+a2.balance);
		System.out.println("enter intrestrate:");
		double intrestRate=sc.nextDouble();
		System.out.println("Intrest Amount:"+ a1.calcIntrest(intrestRate));
		sc.close();

		System.out.println("************************************");

	}

}
