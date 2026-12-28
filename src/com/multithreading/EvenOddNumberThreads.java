package com.multithreading;

public class EvenOddNumberThreads {

	public static void main(String[] args) throws InterruptedException {
		   Thread t1 = new Thread(() -> {
			for (int i = 0; i <= 50; i++) {
				if (i % 2 == 0)
					System.out.println(i);
			}
		});
		Thread t2 = new Thread(() -> {
			for (int i = 0; i <= 50; i++) {
				if (i % 2 != 0)
					System.out.println(i);
			}
		});
		t1.start();
		t1.join();
		t2.start();
		t2.join();
	}
}
