package com.oops;

public class Cat implements AnimalInterface {

	@Override
	public void sound() {
		System.out.println("Cat can sounds like Meow Meow...");
	}

	@Override
	public void sleep() {
		System.out.println("cat can sleep");
	}

	@Override
	public void walk() {
		System.out.println("cat can walk like catWalk");
	}

	@Override
	public void eat() {
	System.out.println("cat can eat rat");	
	}
	@Override
	   public void jump() {
		   System.out.println("cat can jump");
	   }

}
