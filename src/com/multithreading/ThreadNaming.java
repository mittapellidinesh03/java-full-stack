package com.multithreading;

public class ThreadNaming {

	public static void main(String[] args) throws InterruptedException {
		Thread t1 = new Thread(() -> {
			Thread.currentThread().setName("DownloadThread");
			System.out.println(Thread.currentThread().getName());
		});
		Thread t2 = new Thread(() -> {
			Thread.currentThread().setName("UploadThread");
			System.out.println(Thread.currentThread().getName());
		});
		Thread t3 = new Thread(() -> {
			Thread.currentThread().setName("NotifocationThread");
			System.out.println(Thread.currentThread().getName());
		});
		t1.start();
		Thread.sleep(1000);
		t2.start();
		Thread.sleep(1000);
		t3.start();
	}

}
