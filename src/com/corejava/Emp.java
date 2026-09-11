package com.corejava;

public class Emp {
	int empId;
	String EmpName;
	int salary;
	static String companyName = "TCS";
	static int count = 0;

	static void displayCount() {
		System.out.println("company:" + companyName);
		System.out.println("count:" + count);
	}

	{
		count++;
	}

	void display() {
		System.out.println("empId:" + empId);
		System.out.println("Name:" + EmpName);
		System.out.println("salary:" + salary);
	}

	public static void main(String[] args) {
		Emp e = new Emp();
		e.empId = 101;
		e.EmpName = "ram";
		e.salary = 1223000;
		Emp e1 = new Emp();
		e1.empId = 102;
		e1.EmpName = "raj";
		e1.salary = 223000;
		Emp e2 = new Emp();
		e2.empId = 103;
		e2.EmpName = "sam";
		e2.salary = 3323500;
		
		e.display();
		e1.display();
		e2.display();
		displayCount();
	}

}
