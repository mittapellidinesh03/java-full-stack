package com.multithreading;

public class MultiThreadingIntro extends Thread {

	public static void main(String[] args) {
		System.out.println(Thread.currentThread());
		MultiThreadingIntro mt = new MultiThreadingIntro();
		mt.start();
		for (int i = 0; i <= 10; i++) {
			System.out.println("main:" + i);
		}
	}

	@Override
	public void run() {
		System.out.println(Thread.currentThread());
		for (int i = 0; i <= 10; i++) {
			System.out.println("run:" + i);
		}
	}

}
