package com.oops;

class Parent {
	int x = 100;

	Parent() {
		System.out.println("parent");
	}
	private void display() {
		System.out.println("parent");
	}
}

class Child extends Parent {
	int x = 200;

	Child() {
		System.out.println("child");
	}
	void display() {
		System.out.println("child");
	}
}

class GrandChild extends Child {
	public GrandChild() {
		System.out.println("GrandChild");
	}
}

public class PracticeTest {

	public static void main(String[] args) {
		Parent p = new Child();
		System.out.println(p.x);
		System.out.println(((Child) p).x);
		Child c = new Child();
		 c.display();
		new GrandChild();
	}
}
