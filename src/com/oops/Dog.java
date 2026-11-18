package com.oops;

public class Dog implements AnimalInterface {

	@Override
	public void sound() {
		System.out.println("Dog sounds like boww boww..");
	}

	@Override
	public void sleep() {
		System.out.println("Dogs can sleep at day time and roam at night time");
	}

	@Override
	public void walk() {
		System.out.println("Dog can walk and jump");
	}

	@Override
	public void eat() {
		System.out.println("Dogs are NonVeg Lovers");
	}

}
