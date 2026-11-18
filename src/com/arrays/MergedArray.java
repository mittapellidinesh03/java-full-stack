package com.arrays;


class A{
	void show() {
		System.out.println("A");
	}
}

class B extends A{
	 void show() {
		System.out.println("B");
	}
}
public class MergedArray {

	public static void main(String[] args) {
//		int[] a = { 1, 2, 3, 4 };
//		int[] b = { 5, 6, 7, 8 };
//		int[] c = new int[a.length + b.length];
//		int k=0;
//		for (int i = 0; i < a.length; i++) {
//			c[k++] = a[i];
//		}
//		for (int i = 0; i < b.length; i++) {
//			c[k++] = b[i];
//		}
//		System.out.println("Merged Array:");
//		for (int n : c) {
//			System.out.print(n + " ");  10+11+10+10+10+11
//		}
		int x=10;
		System.out.println(x++ + ++x + --x + x-- + ++x + x++);
		    A obj = new B();
		    obj.show();
		    
		    boolean a=true,b=false,c=true;
		    System.out.println(a&&b || c);
		    Integer n=1000,n1=1000;
		    int num=100,num1=100;
		    System.out.println(n==n1);
		    System.out.println(num==num1);
		  
	}

}
