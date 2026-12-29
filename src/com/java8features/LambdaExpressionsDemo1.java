package com.java8features;

@FunctionalInterface
interface In1 {
	void show();
}

interface In2 extends In1 {
}

public class LambdaExpressionsDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started");
		In2 i = () -> System.out.println("Welcome!!");
		i.show();
	}

}
