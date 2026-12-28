package com.multithreading;

public class AlternativeEvenOdd extends Thread {
	int num = 1;

	synchronized void printNumbers(int remainder) {
		while (num <= 50) {
			while (num % 2 != remainder) {
				try {
					wait();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			if (num > 50) {
				notifyAll();
				break;
			}
			System.out.println(Thread.currentThread().getName() + " : " + num);
			num++;
			notifyAll();
		}
	}

	public static void main(String[] args) {
		AlternativeEvenOdd aeo = new AlternativeEvenOdd();
		Thread t1 = new Thread(() -> aeo.printNumbers(1), "Odd");
		Thread t2 = new Thread(() -> aeo.printNumbers(0), "Even");
		t1.start();
		t2.start();
	}

}
