package com.oops;

import java.util.Scanner;

class UserDemo {
	static Scanner sc = new Scanner(System.in);
	String UserName;
	String Password;
}

class Student extends UserDemo {
	void submitAssignment() {
		
		System.out.println("Enter your username:");
		String username = sc.next();
		System.out.println("Enter your password:");
		String password = sc.next();
		UserName = "Dinesh";
		Password = "Dinesh123";
		if (username.equals(UserName) && password.equals(Password)) {
			System.out.println("You have login successfully..");
		} else {
			System.out.println("InCorrect Username or Password");
		}
	}
}

class Instructor extends UserDemo {
	void createCourse() {
		UserName = "Sanjay";
		Password = "Sanjay123";
		System.out.println("Enter your username:");
		String username = sc.next();
		System.out.println("Enter your password:");
		String password = sc.next();
		if (username.equals(UserName) && password.equals(Password)) {
			System.out.println("You have login successfully..");
		} else {
			System.out.println("InCorrect Username or Password");
		}
	}
}

class Admin extends UserDemo {
	void AccessClasses() {
		UserName = "Chandu";
		Password = "Chandu123";
		System.out.println("Enter your username:");
		String username = sc.next();
		System.out.println("Enter your password:");
		String password = sc.next();
		if (username.equals(UserName) && password.equals(Password)) {
			System.out.println("You have login successfully..");
		} else {
			System.out.println("InCorrect Username or Password");
		}
	}
}

public class User {
	public static void main(String[] args) {
		Student s = new Student();
		s.submitAssignment();
		Instructor i = new Instructor();
		i.createCourse();
		Admin a = new Admin();
		a.AccessClasses();
	}

}
