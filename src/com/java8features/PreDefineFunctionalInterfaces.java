package com.java8features;

import java.util.function.Function;
import java.util.function.Predicate;

public class PreDefineFunctionalInterfaces {
	public static void main(String[] args) {

		Predicate<Integer> p1 = (i) -> i % 2 == 0;
		System.out.println(p1.test(10));
		Predicate<String> p2 = (s) -> s.length() >= 15;
		System.out.println(p2.test("java is simple"));
		Predicate<Double> p3 = d -> d > 5000.00;
		System.out.println(p3.test(650000.00));
		Function<String, Integer> f1 = (s) -> s.length();
		System.out.println(f1.apply("Dineshs"));
		Function<Integer, Integer> f2 = i -> i * i;
		System.out.println(f2.apply(99));
		Function<Integer, String> f3 = s2 -> Integer.toString(s2);
		System.out.println(f3.apply(123) +    123);
		Function<String,String> f4=(s)->s.toUpperCase();
		System.out.println(f4.apply("Java is simple"));
 	}

}
