package com.corejava;

public class Arithmetic {
	

	void  getAddition(int a,int b) {
		System.out.println(a + b);
		
	}

	void sub(int a,int b) {
		System.out.println(a - b);
	
	}

	void mul(int a,int b) {
		System.out.println(a * b);
	
	}

	void div(int a,int b) {
		System.out.println(a / b);
		
	}

	void modulus(int a,int b) {
		System.out.println(a % b);
	}
	void calculate(int a,int b) {
		getAddition(a, b);
		sub(a, b);
		mul(a, b);
		div(a, b);
		modulus(a, b);
	}
	public static void main(String[] args) {
		Arithmetic a = new Arithmetic();
		a.calculate(20, 10);

	}

}
