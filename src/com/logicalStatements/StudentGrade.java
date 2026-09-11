package com.logicalStatements;

import java.util.Scanner;

public class StudentGrade {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your marks:");
		int marks = sc.nextInt();
		if(marks>100 || marks<0)
		{
			System.out.println("invalid marks");
		} else if(marks>=90) {
			System.out.println("Grade:A");
		} else if(marks>=75 && marks<=89) {
			System.out.println("Grade:B");
		} else if(marks>=60 && marks<=74) {
			System.out.println("Grade:C");
		} else if(marks>=40 && marks<=59) {
			System.out.println("Grade:D");
		} else {
			System.out.println("Failed!!");
		}
	}

}
