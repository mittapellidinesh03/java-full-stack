package com.logicalStatements;

import java.util.Scanner;

public class AmstrongNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number: ");
		int n = sc.nextInt();
        boolean  status = isAmstrong(n);
        if(status)
        	System.out.println(n+" is a Amstrong Number");
	 else
			System.out.println(n+" is not a Amstrong Number");
	}
	static boolean isAmstrong(int n){
		boolean flag = false;
		int r=0;
		int sumP=0;
		int temp=n;
		int n1=n;
		int count=0;
		//-->This is another way to find count of digits of number
		//String str=Integer.toString(n1);
		//int digitCount=str.length();
		while(n1>0) {
			n1=n1/10;
			count++;
		}
		while(n>0) {
			r=n%10;//153->3->5->1
			n=n/10;//153->15->3
			sumP=(int)(sumP+Math.pow(r,count));// if we convert to string then digitCount should intialize here
		}
		if(sumP==temp)
			flag=true;
		return flag;
	}
}
