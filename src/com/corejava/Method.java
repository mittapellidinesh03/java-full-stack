package com.corejava;

import java.util.Scanner;

public class Method {
	static void method1(String name) {
		System.out.println("name:" + name);
	}

	void method2(int id) {
		System.out.println("your id:" + id);
	}
	void method3(long phone)
	{
		System.out.println("phone:"+phone);
	}

	public static void main(String[] args) {
		Method m = new Method();
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your id:");
		int id = sc.nextInt();
		System.out.println("enter your name:");
		sc.nextLine();
		String name = sc.nextLine();
        System.out.println("Enter ph_no:");
        Long ph=sc.nextLong();
		
		m.method2(id);
		method1(name);
		m.method3(ph);

	}

}
