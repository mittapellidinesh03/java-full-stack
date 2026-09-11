package com.corejava;

import java.math.BigInteger;
import java.math.BigDecimal;

public class TypeCast {

	public static void main(String[] args) {
		int a=0;
		System.out.println(a);
		//int a = 10; // implicit conversion automatically done by java
		//double b = a;
		//System.out.println(b);
		int x = 100; // integer range -2147483648 to 2147483647
		long y = x; // long range -9223372036854775808 to 9223372036854775807
		System.out.println(y);
		char ch = 'A';
		int z = ch;// char range 0 to 65535
		System.out.println(z);
		short m = 20;// short range -32768 to 32767
		float n = m; // float range +-3.4x10^38
		System.out.println(n);
		int s = 130; // explicit conversion convert from large to small
		byte t = (byte) s;// byte -128 to 127 where we gave 298 then total byte values 256
							// output is 130-256 so it is -126
		System.out.println(t);
		double r = 10.86;// double to integer double range +-1.7x10^308;
		int u = (int) r;
		System.out.println(u);
		float f = 128.75f;// removing .75 and print byte value
		byte g = (byte) f;
		System.out.println(g);
		long l = 32768;
		short o = (short) l;// long to short
		System.out.println(o);
		int i = 68;
		char c = (char) i; // int to char
		System.out.println(c);
		double j = 10.5;
		int k = (int) j;// double to int explicit
		double p = k; // int to double implicit
		System.out.println(p);
		BigInteger h = new BigInteger("12345678908482023874");
		BigInteger q = new BigInteger("874635272834949818732");
		BigInteger IntegerResult=h.add(q);
		BigDecimal v=new BigDecimal("7264300.45");
		BigDecimal w=new BigDecimal("7262846.45");
		BigDecimal DecimalResult = v.add(w);
		System.out.println("IntResult:"+IntegerResult);
		System.out.println("DecimalResult:"+DecimalResult);
		
		

		System.out.println("TypeCasting Above");

	}

}
