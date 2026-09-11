package com.corejava;

public class Count {
	 static int count=0;
	  {
		count++;
	}
	public static void main(String[] args) {
		Count obj1 = new Count();
		Count obj3 = new Count();
	

		System.out.println("Count:"+count);
}
}