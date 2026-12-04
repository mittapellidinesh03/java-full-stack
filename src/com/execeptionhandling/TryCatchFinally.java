package com.execeptionhandling;

import java.util.Scanner;

public class TryCatchFinally {

	public static void main(String[] args) {
		try {
			System.out.println("in try");
			try {
			System.out.println("inner try");
			} catch (NullPointerException e) {
				System.out.println("inner catch");
				System.out.println(e.toString());
			}
		} catch (ArithmeticException e) {
//			System.exit(0);
			System.err.println("in catch");
			System.out.println(e.toString());
			System.err.println("catch");
			try {
				System.out.println(100/ 0);
				System.out.println("in catch- try");
			} finally {
				System.out.println("in catch- finally");
			}
		} finally {
			System.out.println("Finally block");
		}

		System.out.println("Hello java");
	}

}