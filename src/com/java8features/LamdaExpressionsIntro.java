package com.java8features;

interface Inter1 {
	void hello();
}

interface Inter2 {
	int add(int i, int j);
}

public class LamdaExpressionsIntro {

	public static void main(String[] args) {
		Inter1 i = () -> System.out.println("Hello guys!!");
		i.hello();
		Inter2 i1 = ( h, j)-> {
				int sum = h + j;
				return sum;
			};
		int sum = i1.add(10, 20);
		System.out.println(sum);
		
	}

}
