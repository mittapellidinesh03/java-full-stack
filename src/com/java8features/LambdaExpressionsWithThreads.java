package com.java8features;

public class LambdaExpressionsWithThreads {

	public static void main(String[] args) {
		Runnable r = () -> {
			for (int i = 0; i <= 10; i++) {
				System.out.println("run:" + i);
			}
		};
		Thread t = new Thread(r);
		t.start();
		for (int i = 0; i <= 10; i++) {
			System.out.println("main:" + i);
		}

	}
}
