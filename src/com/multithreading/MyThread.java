package com.multithreading;

public class MyThread extends Thread {

	public static void main(String[] args) throws InterruptedException{
		System.out.println("main method started ");
		MyThread t = new MyThread();
		t.start();
		t.interrupt();
		System.out.println("main method started");
		System.out.println("RED: Stop");
		Thread.sleep(5000);
		System.out.println("Orange: Ready to Go");
		Thread.sleep(5000);

		System.out.println("Green:Go");
		Thread.sleep(5000);
		for (int i = 0; i <= 10; i++) {
			System.out.println("main:" + i);
		}
		System.out.println("main method Ended ");
	}

	public void run() {
		System.out.println("run method started ");

		for (int i = 0; i <= 10; i++) {
			System.out.println("run:" + i);
			Thread.yield();
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				System.err.println("Got Inturrupted");
				e.printStackTrace();
			}

		}

		System.out.println("run method Ended ");

	}
}
