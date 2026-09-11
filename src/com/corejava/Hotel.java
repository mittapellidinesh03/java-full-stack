package com.corejava;

import java.util.Scanner;

public class Hotel {
	static Scanner sc= new Scanner(System.in);

	String RoomType;
	int price;
	int noOfDays;
	int foodCharges;
	Hotel() {
		 
		System.out.println("enter your roomtype");
		String RoomType=sc.next();
		this(RoomType);
	}

	Hotel(String RoomType) {
		System.out.println("Enter price:");
		int price=sc.nextInt();
		this(RoomType,price);
	}
	Hotel(String RoomType,int price){
		System.out.println("Enter noOfdays:");
		int noOfdays=sc.nextInt();
		this(RoomType,price,noOfdays);
	}
	Hotel(String RoomType,int price,int noOfDays){
		System.out.println("Enter foodCharges:");
		int foodCharges=sc.nextInt();
		this(RoomType,price,noOfDays,foodCharges);
	}
	Hotel(String RoomType,int price,int noOfDays,int foodCharges){
		int roomCost=price*noOfDays;
		int finalBill=roomCost+foodCharges;
		this.RoomType=RoomType;
		this.price=price;
		this.noOfDays=noOfDays;
		this.foodCharges=foodCharges;
		System.out.println("RoomType:"+RoomType);
		System.out.println("price:"+price);
		System.out.println("noOfDays:"+noOfDays);
		System.out.println("foodCharges:"+foodCharges);
		System.out.println("roomCost:"+roomCost);
		System.out.println("finalBill:"+finalBill);
		}
	
	public static void main(String[] args) {
		
		Hotel h = new Hotel();
		sc.close();
	}

}
