package com.corejava;

public class Demo11 {
	static{
		Demo11 d = new Demo11();
		d.method1();
		d.method2();
	}
  
	void method1() {
		System.out.println("method1 called");
	}

	void method2() {
		System.out.println("method2 called");
	}

	public static void main(String[] args) {
		System.out.println("Main Method");
	}

}
