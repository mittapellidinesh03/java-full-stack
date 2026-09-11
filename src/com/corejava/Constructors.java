package com.corejava;

public class Constructors {
	int id;
	String Name;
	int age;

	public Constructors() {// no Arg Constructor
		id = 100;
		Name = "sanjay";
		age = 22;
	}

	public Constructors(int i, String Nm, int ag) { // parameterizad Constructor
		id = i;
		Name = Nm;
		age = age;
	}

	public static void main(String[] args) {
		Constructors c1 = new Constructors();
		c1.display();
		System.out.println("**---------******---------**");
		Constructors c = new Constructors(40, "Dinesh", 22);
		c.display();
	}

	void display() {
		System.out.println("id:" + id);
		System.out.println("Name:" + Name);
		System.out.println("age:" + age);
	}
}
