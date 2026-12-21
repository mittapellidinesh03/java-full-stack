package com.multithreading;

public class MyThread3 implements Runnable {

	public static void main(String[] args) {
		MyThread3 mt = new MyThread3();
		Thread t = new Thread(mt);
		t.start();
		for (int i = 0; i <= 10; i++) {
			System.out.println("java is Hard"+i);
		}
	}

	@Override
	public void run() {
		for (int i = 0; i <= 10; i++) {
			System.out.println("java is simple"+i);
		}
	}

}
