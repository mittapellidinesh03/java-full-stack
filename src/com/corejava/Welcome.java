package com.corejava;

public class Welcome {

	public static void main(String[] args) throws ClassNotFoundException {
		System.out.println("Welcome to java");
		System.out.println(Class.forName("com.corejava.Student"));
		System.out.println(Class.forName("com.mysql.cj.jdbc.Driver"));
		System.out.println(Class.forName("java.lang.String"));

	}

}
