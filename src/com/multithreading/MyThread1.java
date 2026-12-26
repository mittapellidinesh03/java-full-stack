package com.multithreading;

public class MyThread1 extends Thread {
	String name;
	Double Attendance;

	public MyThread1(String name, Double attendance) {
		super();
		this.name = name;
		Attendance = attendance;
	}
	@Override
	public void run() {
		super.run();
		System.out.println("Name:"+name);
		System.out.println("Attendance:"+Attendance);
	}

	public static void main(String[] args) {

		System.out.println("main method started");
		MyThread1 mt1 = new MyThread1("Prashanth",100.0);
		MyThread1 mt2 = new MyThread1("Tharun",90.0);
		MyThread1 mt3 = new MyThread1("SANJAY",85.0);
		mt1.start();
		mt2.start();
		mt3.start();
	

		System.out.println("main method Ended");
	}
	

}
