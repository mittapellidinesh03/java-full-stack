package com.execeptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Arithmatic {
	public static void main(String[] args) {
		System.out.println("Arithmatic");
		try {
			Scanner sc = new Scanner(System.in);
			System.out.println(10 / 2);
			System.out.println(10.5/0);//Infinity
			System.out.println(0/10.5);//0.0
			System.out.println(10.5/0.0);//Infinity
			System.out.println(0.0/10.5);//0.0
			System.out.println(0.0/10);//0.0
			System.out.println(0.0/0.0);//Nan(Not a number)
			System.out.println(0.0/0);//Nan
			System.out.println(0/0.0);//Nan
		
			System.out.println("enter a number:");
			int a = sc.nextInt();
			System.out.println("enter another number:");
			int b = sc.nextInt();

			System.out.println("in try");
			System.out.println(a / b);
			
		} catch (InputMismatchException|ArithmeticException e) {
				  System.err.println("in catch");
				  System.out.println(e.getMessage());	
				  e.printStackTrace();
			System.out.println("something went wrong.. input is in positive integers ");
		}

		System.out.println("hello java vcube");
		System.out.println("hello java vcube");
		String s1 = "Dinesh";
		System.out.println(s1.length());//6

		String s3 = "null";
		System.out.println(s3.length());//4
		int[] arr=new int[3];
		try {

//			String s2 = "java";
//			System.out.println(s2.charAt(4));//indexOutofBoundException
//			String s4 = null;
//			System.out.println(s4.length());//NullpointerException
			
			arr[0]=4;
			arr[1]=3;
			arr[2]=2;
			arr[3]=1;
		}catch(Exception e) {
//			System.out.println(e);
			System.err.println(e.toString());
//			System.out.println(e.getMessage());
//			e.printStackTrace();
		}
		for(int a:arr) {
			System.out.println(a);
		}
		System.out.println("hello");
	}
	
}
