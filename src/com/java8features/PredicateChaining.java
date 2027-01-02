package com.java8features;

import java.util.function.Predicate;

public class PredicateChaining {

	public static void main(String[] args) {
  //Predicate Chaining
		String[] names = { "Sooryavamshi", "Gill", "Hardhik", "Axar", "Virat", "Rohit", "Dhoni" };
		Predicate<String> p1 = (s) -> s.startsWith("S");
		Predicate<String> p2 = (s) -> s.contains("l");
		Predicate<String> p3 = (s) -> s.endsWith("i");
		Predicate<String> p4 = p1.or(p2).and(p3);
		Predicate<String> p5=p4.negate();
		for (String name : names) {
			if (p5.test(name))
				System.out.println(name);
		}
	}

}
