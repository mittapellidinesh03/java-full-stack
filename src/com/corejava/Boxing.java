package com.corejava;

public class Boxing {

	public static void main(String[] args) {
		int a = 10;//primitive
		Integer i = a;//object datatype   --->conversion of int to integer (auto boxing)
		System.out.println(i);
		Integer b = 20;//object
		int w = b;//primitive datatype   --->conversion of integer to int (auto unboxing)
		System.out.println(w);
		int x = 123;
		float f = 25f;
		double d = 255.65;
		char c = 68;
		String s = "Dinesh";
		boolean t = true;
		int m=100;//Decimal literal
		int n=012;//octal literal
		int o=0b011011;//binary literal
		int p=0x243;//hexaDecimal literal
		int q=0xabc;
		System.out.println("integer literal:" + x);
		System.out.println("float literal:" + f);
		System.out.println("double literal:" + d);
		System.out.println("char literal:" + c);
		System.out.println("String literal:" + s);
		System.out.println("boolean literal:" + t);
		System.out.println("Decimal literal:"+m);
		System.out.println("octal literal:"+n);
		System.out.println("binary literal:"+o);
		System.out.println("hexaDecimal literal:"+p);
		System.out.println("hexaDecimal literal:"+q);
		
	
	}

}
