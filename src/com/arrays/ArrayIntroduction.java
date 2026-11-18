package com.arrays;

public class ArrayIntroduction {

	public static void main(String[] args) {
		int[] ages = new int[5];
		ages[0] = 21;
		ages[1] = 22;
		ages[2] = 21;
		ages[3] = 23;
		ages[4] = 20;
		int sum=0;
		System.out.println("*******sum of elements with foreach***************");
		for (int age : ages) {
			System.out.println(age);
			sum=sum+age;
		}
		System.out.println("sum of ages: "+sum);
		System.out.println("*******addition of elements with while***************");
		int i=0;
		int add=0;
		while (i < ages.length) {
			System.out.println(ages[i]);
			add=add+ages[i];
			i++;
		}
		System.out.println("addition of ages: "+add);
		System.out.println("******displaying characters with foreach***************");
		char[] c = new char[5];
		c[0]='M';
		c[1]='A';
		c[2]='N';
		c[3]='O';
		c[4]='J';
		for(char s:c) {
			System.out.println(s);
		}
		
	}
}
