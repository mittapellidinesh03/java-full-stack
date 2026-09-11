package com.corejava;

public class Company {
     String Employee;
     double salary;
     int id;
	static String CompanyName = "VGSE";

	public Company() {
		this(101);
		System.out.println("no arg constructor");
	}

	public Company(int id) {
		this(id, "krupakar");

	}

	public Company(int id, String Employee) {
		this(id, Employee, 100000d);
	}

	public Company(int id, String Employee, double salary) {
		System.out.println("3 parameter Constructor");
		this.Employee=Employee;
		this.salary=salary;
		this.id=id;
		this.CompanyName=CompanyName;
	}

	void display() {
		System.out.println("CompanyName:" + CompanyName);
		System.out.println("id:" + id);
		System.out.println("Employee:" + Employee);
		System.out.println("salary:" + salary);
		
	}

	public static void main(String[] args) {
		System.out.println("====Employeee1 Details===");
		Company c1 = new Company();
		c1.display();
	}
}
