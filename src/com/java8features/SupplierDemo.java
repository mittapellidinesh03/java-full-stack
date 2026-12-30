package com.java8features;

import java.util.Date;
import java.util.function.Supplier;

public class SupplierDemo {

	public static void main(String[] args) {
		System.out.println((int) (Math.random() * 10));
		Supplier<String> s = () -> {
			String otp = "";
			for (int i = 0; i <= 6; i++) {
				otp = otp + (int) (Math.random() * 10);
			}
			return otp;
		};
		System.out.println(s.get());

		Supplier<Date> s1 = () -> {
			Date d = new Date();
			return d;
		};
		System.out.println(s1.get() );
		Supplier<String> s2 = () -> {
			String s3 = "java";
			String s4 = " is very simple ";
			return s3 + s4;
		};

		System.out.println(s2.get());
	}

}
