package com.oops;

public class Animal {

	public static void main(String[] args) {
   System.out.println("Welcome To Animal Park");
   System.out.println("Cat Information");
   
   Cat c=new Cat();
   Dog d=new Dog();
   c.eat();
   c.sleep();
   c.walk();
   c.sound();
   AnimalInterface.run();
   c.jump();
   d.eat();
   d.sleep();
   d.walk();
   d.sound();
   d.jump();
   
	}

}
