package com.corejava;

public class Person {
	int id;
	String Name;
	int age;
	double salary;
  
	public Person(int id, String Name, int age,double salary) {
		
		this.id=id;
		this.Name=Name;
		this.age=age;
		this.salary=salary;
		System.out.println("four arg constructor called for person");
	}

	public static void main(String[] args) {
		System.out.println("main method started for Person");
	}

}

class Employ extends Person {
	int id;
	String Name;
	int age;
	double salary;
	Employ(int id,String Name,int age,double salary){
		super(100,"krupakar",23,1000000);
		this.id=id;
		this.Name=Name;
		this.age=age;
		this.salary=salary;
	}
	public static void main(String[] args) {
		System.out.println("main method started for Emp");

		
		Employ e1= new Employ(102,"sanjay",24,2000000);
		e1.display();
	}

	void display() {
		System.out.println("id of person:" +super.id);
		System.out.println("Name of Person:" + super.Name);
		System.out.println("Age of the Person:" + super.age);
		System.out.println("salary of the person:" +this.salary);
	}
}
