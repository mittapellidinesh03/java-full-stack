package com.java8features;

import java.util.Date;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

class Student {
	String name;
	double marks;

	public Student(String name, double marks) {
		super();
		this.name = name;
		this.marks = marks;
	}
}

public class StudentDemo {

	public static void main(String[] args) {
		Student s1 = new Student("tharun", 89);
		Student s2 = new Student("sanjay", 95);
		Student s3 = new Student("charan", 100);
		Student s4 = new Student("Dinesh", 85);
		Student s5 = new Student("AKhil", 60);
		Function<Student, String> f1 = (st) -> {
			String grade = "";
			if (st.marks >= 90) {
				grade = "A";
			} else if (st.marks >= 80) {
				grade = "B";
			} else if (st.marks >= 60) {
				grade = "C";
			} else if (st.marks >= 40) {
				grade = "D";
			} else if (st.marks >= 35) {
				grade = "Pass";
			} else {
				grade = "Fail";
			}
			return grade;
		};
		Predicate<Student> p1 = (st) -> st.marks >= 80;
		Predicate<Student> p2 = (st) -> st.name.contains("r");
		Predicate<Student> p3 = p1.or (p2);
		Supplier<Date> sp = () -> {
			return new Date();
		};
		Consumer<Student> c1 = (s) -> {
			System.out.println(s.name);
			System.out.println(s.marks);
			System.out.println("Grade:" + f1.apply(s));
			System.out.println(sp.get());
			System.out.println("************");
		};

		Student[] students = { s1, s2, s3, s4, s5 };
		for (Student s : students) {
			if (p3.test(s)) {
				c1.accept(s);
			}
		}
	}
}
