package com.corejava;

public class MethodType2 {
	static void method1(String a) {
		System.out.println(a);
	}

	static void method2(int a) {

		System.out.println(a);
	}

	static void method3(int a, int b) {
		a = 10;
		b = 30;
		System.out.println(a + b);
	}

	static void method4(int a, int b) {
		System.out.println(a - b);
	}

	static void method5(int a, int b) {
		System.out.println(a * b);
	}

	static void method6(int a, int b) {
		System.out.println(a / b);
	}

	static void method7(int a, int b) {
		System.out.println(a % b);
	}

	static void method8(int a) {
		for (a = 0; a < 20; a++) {
			int sum = a + (a + 1);
			System.out.println(sum);
		}
	}

	static void method9(int a) {
		for (int i = 1; i <= 10; i++)
			System.out.println(a + "x" + i + "=" + (a * i));
	}

	static void method10(int a) {
		if (a % 2 == 0)
			System.out.println("even");
		else
			System.out.println("odd");
	}

	static void method11(float a, int b) {
		int sum = (int) a + b;
		System.out.println(sum);
	}

	static void method12(double a, float b) {
		a = a * a;
		b = b * b * b;
		System.out.println(a);
		System.out.println(b);
	}

	static void method13(long a, int b) {
		b = (int) (a + b);
		System.out.println(b);

	}

	static void method14(int b) {
		if (b > 18)
			System.out.println("eligible for vote");
		else
			System.out.println("not eligible for vote");
	}

	static void method15(double a, int b, float c) {
		b = (int) (a + c);
		System.out.println(b);
	}

	static void method16(Integer i) {
		float b = (int) i;
		System.out.println("b is :" + b);
	}

	static void method17(int a, float b) {
		a = 0123;
		b = (float) 043.55d;
		System.out.println(a);
		System.out.println(b);
	}

	static void method18(int a, float b) {

		System.out.println(b - a);

	}

	static void method19(float f, char c) {
		f = 'A';
		c = 213;
		System.out.println(f);
		System.out.println(c);
	}
	static boolean method20(String a,boolean b) {
		System.out.println(a);
		System.out.println(b);
		return false;
	}
	static void method21(Float f,long l) {
		f=(float)258.5d;
		l=3456l;
		int a=(int)l;
		System.out.println(a);
		System.out.println(f);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		method1("Dinesh");
		method2(23);
		method3(10, 20);
		method4(50, 15);
		method5(20, 4);
		method6(120, 5);
		method7(43, 7);
		method8(1);
		method9(5);
		method10(32);
		method11(3.4f, 45);
		method12(5.6d, 3.5f);
		method13(1234, 345);
		method14(100);
		method15(23, 0, 100);
		method16(10);
		method17(1, 3.4f);
		method18(234, (float) 23456d);
		method19( 0,' ');
		method20("Krupakar",true);
		method21(0.0f,45l);
		
	}

}
