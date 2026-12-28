package com.multithreading;

class BankAccount {
	int balance = 5000;

	synchronized void withdraw(int amount) {
		if (balance >= amount) {
			System.out.println(Thread.currentThread().getName() + " WithDrawn:" + amount);
			balance = balance - amount;
		} else {
			System.out.println(Thread.currentThread().getName() + " InSufficient Balance");
		}
	}
}

public class BankBalance {

	public static void main(String[] args) throws InterruptedException {
		BankAccount account = new BankAccount();
		Thread t1 = new Thread(() -> account.withdraw(4000), "Thread1");
		Thread t2 = new Thread(() -> account.withdraw(4000), "Thread2");
		t1.start();
		t2.start();
		t1.join();
		t2.join();
		System.out.println("Remaining Balance:" + account.balance);
	}
}
