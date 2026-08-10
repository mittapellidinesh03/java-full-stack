package com.corejava;

public class Methods {
	static void method1() {
		System.out.println("method1");
	}

	void method2() {
		System.out.println("method2");
		method1();
	}

	static void method3() {
		
		System.out.println("method3");
		 Methods m3=new Methods();
		m3.method2();

	}

	void method4() {
		System.out.println("method4");
		method3();
	}

	static void method5() {
      
		System.out.println("method5");
		  Methods m3=new Methods();
		  m3.method4();
      
	}

	public static void main(String[] args) {
		System.out.println("MAIN METHOD STARTED");
		method5();
		System.out.println("MAIN METHOD ENDED");

	}

}
