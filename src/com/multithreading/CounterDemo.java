package com.multithreading;

public class CounterDemo {

	int count = 0;

	synchronized void increment() {
		count++;
	}

	public static void main(String[] args) throws InterruptedException {

		CounterDemo cd = new CounterDemo();

		Thread t1 = new Thread(() -> {
			for (int i = 1; i <= 1000; i++) {
				cd.increment();
			}
		});
		Thread t2 = new Thread(() -> {
			for (int i = 1; i <= 1000; i++) {
				cd.increment();
			}
		});
		t1.start();
		t2.start();
		t1.join();
		t2.join();
		System.out.println("count:" + cd.count);
	}

}
