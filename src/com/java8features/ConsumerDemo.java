package com.java8features;

import java.util.function.Consumer;

public class ConsumerDemo {

	public static void main(String[] args) {

		Consumer<String> c1 = (s) -> System.out.println(s);
		c1.accept("java8 is damn simple than your regular classes");
		Consumer<Integer> c2 = i -> {
			int a = 100;
			System.out.println(a * i);
		};
		c2.accept(5);
		Consumer<Integer> c3 = (c) -> {
			int b = 2000;
			System.out.println(b - c);
		};
		c3.accept(500);
	}

}
