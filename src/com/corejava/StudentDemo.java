package com.corejava;

public class StudentDemo {
	static String college;
	static int count=0;
	int Stno;
	String name;
	short marks;
	char grade;
	static {
		college="vaageswari college";
		System.out.println("college:"+college); 
	}
	{
		count++;
	}
	static void show() {
		System.out.println("count:"+count);
	}


	void display() {
		System.out.println("Stno:" + Stno);
		System.out.println("name:" + name);
		System.out.println("marks:" + marks);
		System.out.println("grade:" + grade);

	}

	public static void main(String[] args) {
		StudentDemo s = new StudentDemo();
		s.Stno = 101;
		s.name = "kiran";
		s.marks = 100;
		s.grade = 'A';

		StudentDemo s1 = new StudentDemo();
		s1.Stno = 102;
		s1.name = "ram";
		s1.marks = 88;
		s1.grade = 'B';
		StudentDemo s2 = new StudentDemo();
		s2.Stno = 103;
		s2.name = "raj";
		s2.marks = 76;
		s2.grade = 'C';
		s.display();
		s1.display();
		s2.display();  
		show();
	}

}
