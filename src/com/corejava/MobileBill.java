package com.corejava;

import java.util.Scanner;

public class MobileBill {
	
	public MobileBill() {
		this("Xiaomi", "redmi note 13");
		System.out.println("no arg constructor");
	}

	public MobileBill(String Mobile, String model) {
		this(Mobile, model, 0);
		System.out.println("two arg constructor");
	}

	public MobileBill(String Mobile, String model, int quantity) {
		this(Mobile, model, quantity, 0);
		System.out.println("three arg constructor");
	}

	public MobileBill(String Mobile, String model, int quantity, int price) {
		this(Mobile, model, quantity, price, 0);
		System.out.println("four arg constructor");
	}

	public MobileBill(String Mobile, String model, int quantity,float price, int deliveryCharges) {
		double Cost = price * quantity;
		double finalBill = Cost + deliveryCharges;
		System.out.println("Mobile:"+Mobile);
		System.out.println("model"+model);
		System.out.println("quantity:"+quantity);
		System.out.println("price:"+price);
		System.out.println("deliveryCharges"+deliveryCharges);
		System.out.println("cost:" +Cost);
		System.out.println("finalBill:" + finalBill);
		System.out.println("five arg constructor");
	}

	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Mobile Name:");
		String Mobile = sc.next();
		System.out.println("Enter Mobile model:");
		String model = sc.next();
		System.out.println("Enter Mobile quantity:");
		int quantity = sc.nextInt();
		System.out.println("Enter Mobile price:");
		float price = sc.nextFloat();
		System.out.println("Enter Mobile Delivery Charges:");
		int deliveryCharges = sc.nextInt();
		new  MobileBill(Mobile,model,quantity,price,deliveryCharges);
		sc.close();
	}

}
