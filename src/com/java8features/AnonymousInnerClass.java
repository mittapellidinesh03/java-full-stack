package com.java8features;

class Test {
	void method1() {
		System.out.println("method1 called!");
	}
}

interface In3 {
	void show();
}

public class AnonymousInnerClass {

	public static void main(String[] args) {

		Test t1 = new Test() { // Anonymous Inner Class extends Text
			void method1() {
				System.out.println("overrided Method1 called!");
			}
		};
		In3 i = new In3() {
			@Override
			public void show() {
				System.out.println("show  method called!");
			}

		};

		In3 i1 = () -> System.out.println("show  method called!");

		Test t = new Test();
		t.method1();
		t1.method1();
		i.show();
		i1.show();

	}

}
