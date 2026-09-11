package com.corejava;

public class Vcube {
	String Institute;
	String Course;
	int yop;
	double fees;
	public Vcube() {
		this("Vcube","JFS");
		System.out.println("no- Arg Constructor called...");
	}

	

	public Vcube(String Institute, String Course) {
		this(Institute,Course,2026);
		System.out.println("two arg constructor called!");
	}

	public Vcube(String Institute, String Course, int yop) {
		this(Institute,Course,yop,30000);
		System.out.println("three arg constructor called!");
	}

	public Vcube(String Institute, String Course, int yop, double fees) {
		this.Institute=Institute;
		this.Course=Course;
		this.yop=yop;  
		this.fees = fees;
		System.out.println("four  arg constructor called!");
	}

	public static void main(String[] args) {
		Vcube v1 = new Vcube();
		v1.display();
		System.out.println("*********************************");
		
		
	}

	void display() {
		System.out.println("Coaching Center:" + Institute);
		System.out.println("Course:" + Course);
		System.out.println("Year of pass:" + yop);
		System.out.println("fees:" + fees);
	}
}
