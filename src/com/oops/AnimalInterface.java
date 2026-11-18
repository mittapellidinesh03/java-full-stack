package com.oops;

public interface AnimalInterface {
   public void sound();
   public void sleep();
   public void walk();
   public void eat();
   default void jump() {
	   System.out.println("animals can jump");
   }
   static void run() {
	   System.out.println("Animals can run");
   }
}
