
package com.corejava;

public class Student1 {
	int stId;
	String Sname;
	String courseName;
	static String College="VGSE";
	static String principal="ramanujan";
	int intialmarks;
	void displayStudents() {
		System.out.println("StudentId:"+stId);
		System.out.println("StudnetName:"+Sname);
		System.out.println("course:"+courseName);
		System.out.println("Marks:"+intialmarks);
		
	}
	static void displayCollege() {
		System.out.println("College:"+College);
		System.out.println("principal:"+principal);
	}
	void Display(int marks) {
		intialmarks=marks;
	
		
	}
	static void changePrincipal() {
		principal="Padmakar";
		System.out.println("principal:"+principal);
	}
	
	public static void main(String[] args)
	{
		displayCollege();
		System.out.println("-------Student Details-------");
		Student1 s1=new Student1();
		s1.stId=100;
		s1.Sname="Sanjay";
		s1.courseName="b tech";
		s1.intialmarks=90;
		s1.displayStudents();
		
		Student1 s2=new Student1();
		s2.stId=200;
		s2.Sname="chandu";
		s2.courseName="b tech";
		s2.intialmarks=83;
		s2.displayStudents();
		s1.Display(96);
		s2.Display(89);
		System.out.println("Student marks updated");
		s1.displayStudents();
		s2.displayStudents();
		System.out.println("pricipal is changed");
		changePrincipal();
	}
}
