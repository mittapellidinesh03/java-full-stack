package com.multithreading;

class PagePrinter {
	static synchronized void PrintDocument(String document) {
		for (int i = 1; i <= 5; i++) {
			System.out.println(document + "Page:" + i);
		}
	}
}

public class Documents {

	public static void main(String[] args) {
		Thread t1 = new Thread(() -> PagePrinter.PrintDocument("JAVA"));
		Thread t2 = new Thread(() -> PagePrinter.PrintDocument("Java Script"));
		Thread t3 = new Thread(() -> PagePrinter.PrintDocument("SpringBoot"));
		Thread t4 = new Thread(() -> PagePrinter.PrintDocument("React"));
		Thread t5 = new Thread(() -> PagePrinter.PrintDocument("SQL"));
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		t5.start();
	}

}
