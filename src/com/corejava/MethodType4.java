package com.corejava;

import java.math.BigDecimal;

public class MethodType4 {
	static int method1(int b, int b1) {
		int c = b1 + b;
		System.out.println("a+b:" + c);
		return c;
	}

	static int method2(int id, String name, int age, float height) {
		System.out.println(id);
		System.out.println(name);
		System.out.println(age);
		System.out.println(height);
		return age;
	}

	static Integer method3(int marks, int totalMarks) {
		int percentage = (marks * 100) / totalMarks;
		System.out.println(percentage);
		return totalMarks;
	}

	static double method4(double intrest, double principle, double time) {
		double SI = (principle * intrest * time) / 100;
		System.out.println(SI);
		return SI;
	}

	static double method5(double price, double discountPercentage) {
		double discountAmount = (discountPercentage * price) / 100;
		System.out.println("Amount:" + discountAmount);
		return discountAmount;
	}

	static double method6(double price, double discountAmount) {
		double finalprice = price - discountAmount;
		System.out.println("final price:" + finalprice);
		return finalprice;
	}

	int marks = 0;

	MethodType4 method7(int a) {

		 marks = marks +a;
		return this;
	}

	MethodType4 method8(int a) {
		 marks = marks-a;
		return this;
	}

	MethodType4 method9(int a) {
		marks= marks * a;
		return this;
	}
	MethodType4 method10() {
	System.out.println("marks:"+marks);
	return this;
	}
	// bank name  no balance deposit withdraw,intrest details
	static double balance=10000;
	static double method11(String name,double balance, long accNo)
	{
		System.out.println("Name:"+name);
		System.out.println("balance:"+balance);
		System.out.println("accN0:"+accNo);
		return balance;
	}
	static double method12(double amount)
	{
		double updatebalance=balance+amount;
		System.out.println("deposited amount:"+updatebalance);
		balance=updatebalance;
		return updatebalance;
		
	}
	static double method13(double amount)
	{
		double updatebalance2=balance-amount;
		System.out.println("withDraw amount:"+updatebalance2);
		return updatebalance2;
	}
	static double method14(double balance,double rate,double time)
	{
		double SI=(balance*rate*time)/100;
		System.out.println("Simple intrest:"+SI);
		return SI;
	}
	//product price quantity subtotal(),discount(),final amount(),displaybill()
	static String method15(String product) {
		System.out.println("product:"+product);
	  return product;
	}
	static double method16(double price,double quantity) {
		double subTotal=price*quantity;
		System.out.println("price:"+price);
		System.out.println("quantity:"+quantity);
		System.out.println("Total:"+subTotal);
		return subTotal;
	}
	static double method17(double subTotal) {
		double discount= (15*subTotal)/100;
		double finalAmount=subTotal-discount;
		System.out.println("discount:"+discount);
		System.out.println("finalBill:"+finalAmount);
		return finalAmount;
	}
	// name no plan extra data data charge(),gst(),bill() displaybill();
	static int method18(String name,int data) {
		System.out.println("name:"+name);
		System.out.println("MonthlyPlan");
		System.out.println("data:"+data);
		return data;
	}
	static int method19(int data) {
		int extraData=15;
		int totalData=data+extraData;
		System.out.println("totalData:"+totalData);
		return totalData;
	}
	static int method20(int totalData) {
		int gst=8;
		int finalBill=totalData+gst;
		System.out.println("finalBill:"+finalBill);
		return finalBill;
	}
	public static void main(String[] args) {
		MethodType4 m = new MethodType4();
		method1(3, 6);
		method2(10, "krupakar", 23, 4.5f);
		method3(50, 200);
		method4(5000, 5, 2);
		method6(5000, method5(5000, 20));
		m.method7(500).method8(300).method9(6).method10();
		method11("raj",10000, 1234567890);
		method12(5000);
		method13(1000);
		System.out.println(balance);
		method14(balance,5,2);
		method15("iphone");
		method17(method16(100000,3));
		method20(method19(method18("jio", 350)));
		
	}

}
