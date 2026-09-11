package com.corejava;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.Scanner;

public class MethodType1 {
	Scanner sc = new Scanner(System.in);

	void method1() {

		System.out.println("enter num:");
		int num = sc.nextInt();
		if (num % 2 == 0) {
			System.out.println("even");
		} else {
			System.out.println("odd");
		}
	}

	void method2() {
		System.out.println("enter number:");
		int n = sc.nextInt();

		if (n > 0) {
			System.out.println("positive");
		} else if (n == 0) {
			System.out.println("zero");
		} else {
			System.out.println("negetive");
		}
	}

	void method3() {
		System.out.println("hello java!!");
	}

	void method4() {
		String Name = "Dinesh";
		int age = 23;
		String city = "hyd";
		System.out.println("Name:" + Name);
		System.out.println("Age:" + age);
		System.out.println("city:" + city);
	}

	void method5() {
		int a = 10;
		int b = 20;
		int c = a + b;
		System.out.println("sum:" + c);
	}

	void method6() {
		int a = 20;
		int b = 10;
		int c = a - b;
		System.out.println("sub:" + c);
	}

	void method7() {
		int a = 2;
		int b = 6;
		System.out.println(a * b);
	}

	void method8() {
		int a = 50;
		int b = 10;
		int result = a / b;
		System.out.println("result:" + result);

	}

	void method9() {
		int a = 50;
		int b = 8;
		int result = a % b;
		System.out.println("result:" + result);
	}

	void method10() {
		int a = 234;
		a *= a;
		System.out.println("square of num:" + a);
	}

	void method11() {
		int a = 2;
		a = a * a * a;
		System.out.println("cube:" + a);
	}

	void method12() {
		int a = 10;
		int b = 12;
		System.out.println("Area of rectangle:" + 0.5 * a * b);
	}

	void method13() {
		for (int n = 1; n <= 10; n++)
			System.out.println(n + " ");
	}

	void method14() {
		int n;
		for (n = 1; n <= 10; n++)
			n = n + 1;
		System.out.println("sum:" + n);
	}

	void method15() {
		int a = 21;
		int b = 12;
		if (a > b)
			System.out.println("min:" + b);
		else
			System.out.println("max" + a);
	}

	void method16() {
		System.out.println("Dinesh");
		method17();
	}

	void method17() {
		int marks = 25;
		if (marks > 35)
			System.out.println("pass");
		else
			System.out.println("fail");
		method18();
	}

	void method18() {
		int num = 25;
		if (num % 5 == 0)
			System.out.println("divisible by 5");
		else {
			System.out.println("Not divisible by 5");
		}
		method19();
	}

	void method19() {
		for (int i = 1; i <= 20; i++)
			if (i % 2 == 0)
				System.out.println(i);
		method20();
	}

	void method20() {
		int n = 5;
		for (int i = 0; i <= 10; i++)
			System.out.println(n + "x" + i + "=" + i * 5);
		System.out.println("Methods are called by one method in main");
	}

	static void method21() {
		int a = 10;
		byte b = (byte) a;
		System.out.println("b:" + b);
	}

	static void method22() {
		long l = 123098000;
		int i = (int) l;
		System.out.println(i);
	}

	static void method23() {
		double d = 34.55d;
		float f = (float) d;
		System.out.println(f);
	}

	static void method24() {
		float f = 23.5f;
		int i = (int) f;
		System.out.println(i);
	}

	static void method25() {
		BigInteger i = new BigInteger("12345678909098764");
		BigInteger d = new BigInteger("232345678934678909876");
		System.out.println(i.add(d));
	}

	static void method26() {
		BigDecimal d = new BigDecimal("234.4567890");
		BigDecimal d1 = new BigDecimal("45678.098765432");
		System.out.println(d.multiply(d1));
	}

	static void method27() {
		int i = 234;
		double d = i;
		System.out.println(d);
	}

	static void method28() {
		String college = "VGSE";
		System.out.println("collegeName:" + college);
	}

	static void method29() {
		LocalDateTime now = LocalDateTime.now();
		System.out.println("current date and time:" + now);
	}

	static void method30() {
		int i = 30;
		int x = 40;
		System.out.println("Average:" + (i + x) / 2);
	}

	static void method31() {
		for (int i = 0; i < 20; i++) {
			i += 1;
			System.out.println(i);
		}
	}

	static void method32() {
		int[] arr = { 2, 3, 4, 5 };
		System.out.println("length:" + arr.length);
	}

	static void method33() {
		String Company = "Delloite";
		System.out.println("CompanyName:" + Company);
	}

	static void method34() {
		int i = 10;
		float f = 23.4f;
		double d = 45.76d;
		System.out.println("integer:" + i);
		System.out.println("float:" + f);
		System.out.println("double:" + d);
	}

	static void method35() {
		for (int i = 0; i < 20; i++) {
			if (i % 2 == 0)
				System.out.println(i);
		}
	}

	static void method36() {
		int D = 01234;
		int s = 0x45abc;
		int t = 0b010110;
		System.out.println("Octal:" + D);
		System.out.println("hexaDecimal:" + s);
		System.out.println("binay:" + t);
	}

	static void method37() {
		Integer s = 2234;
		Float f = 24.3F;
		Double d = 23.45d;
		Character c = 97;
		System.out.println("Integer:" + s);
		System.out.println("Float:" + f);
		System.out.println("Double:" + d);
		System.out.println("Character:" + c);
	}

	static void method38() {
		int n = 10;
		{
			n = 20;
			System.out.println(n);
		}
		System.out.println(n);
	}

	static void method39() {
		int a = 12;
		int b = 6;
		System.out.println(a++ + ++a + ++b + --a + b-- + b++);
	}

	static void method40() {
		int x = 5;
		x += 5;
		int y = x + 4;
		System.out.println(x + y);
	}

	static void method41() {
		int a = 3;
		a *= 3;
		int b = a + 9;
		System.out.println("multiply:" + (a * b));
	}

	static void method42() {
		String s = new String();
		s = "Sanjay";
		System.out.println(s);
	}

	static void method43() {
		Boolean b = true;
		System.out.println(b);

	}

	static void method44() {
		int a = 20;
		MethodType1 m4 = new MethodType1();
		int b = a + 15;
		System.out.println(a + " " + b + " " + b);
	}

	static void method45() {
		System.out.println("Welcome Guys...");
		System.out.println("Vcube coaching center");
		System.out.println("java full stack");
	}

	static void method46() {
		Character c = 'X';
		Integer i = 23;
		String s = "Sathyaraj";
		System.out.println(c);
		System.out.println(i);
		System.out.println(s);
	}

	static void method47() {
		int a = 2;
		double area = 3.14 * a * a;
		System.out.println(area);
	}

	static void method48() {
		for (int i = 10; i >= 1; i--) {
			System.out.println(i);
		}
	}

	static void method49() {
		for(int i=0;i<20;i++)
			if(i/2!=0)
		System.out.println(i);
	}

	static void method50() {
		System.out.println("50 methods Completed....!!!");
	}

	public static void main(String[] args) {
		MethodType1 m = new MethodType1();

		m.method1();
		m.method2();
		m.method3();
		m.method4();
		m.method5();
		m.method6();
		m.method7();
		m.method8();
		m.method9();
		m.method10();
		m.method11();
		m.method12();
		m.method13();
		m.method14();
		m.method15();
		m.method16();
		method21();
		method22();
		method23();
		method24();
		method25();
		method26();
		method27();
		method28();
		method29();
		method30();
		method31();
		method32();
		method33();
		method34();
		method35();
		method36();
		method37();
		method38();
		method39();
		method40();
		method41();
		method42();
		method43();
		method44();
		method45();
		method46();
		method47();
		method48();
		method49();
		method50();

	}
}
