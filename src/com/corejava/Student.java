package com.corejava;

import java.rmi.MarshalledObject;

public class Student {
	// declaration
	// static variables
	static String collegeName;
	static String location;
	// instance varaibles
	String name;
	int roll_no;

	public static void main(String[] args) {
		// accessing the data
		System.out.println("Welcome to VGSE");
	    collegeName="VGSE";
	    location="HYD";
		Student d = new Student();
		d.roll_no=1;
		d.name="DINESH";
		System.out.println("College:" + collegeName);
		System.out.println("location:" + location);
		System.out.println("roll no:" + d.roll_no);
		System.out.println("name:" + d.name);
		Student c = new Student();
		c.roll_no=2;
		c.name="AKHIL";
		System.out.println("College:" + collegeName);
		System.out.println("location:" + location);
		System.out.println("roll no:" + c.roll_no);
		System.out.println("name:" + c.name);
		Student a = new Student();
		collegeName="CHITS";
		location="JGL";
		a.roll_no=3;
		a.name="VINAY";
		System.out.println("College:" + collegeName);
		System.out.println("location:" + location);
		System.out.println("roll no:" + a.roll_no);
		System.out.println("name:" + a.name);
		Student e = new Student();
		e.roll_no=4;
		e.name="CHANDU";
		System.out.println("College:" + collegeName);
		System.out.println("location:" + location);
		System.out.println("roll no:" + e.roll_no);
		System.out.println("name:" + e.name);
	}
}