package com.logicalStatements;

import java.util.Scanner;

public class ElectricBill {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Connection type:");
        String conn=sc.next();
        switch(conn) {
        case "Domestic"->{
        	System.out.println("enter your units:");
        	int units=sc.nextInt();
        	if(units<=100) {
        		System.out.println("rate as per unit:2rs");
        		int charge=units*2;
        		System.out.println("bill:"+charge);
        	}else if(units>=300) {
        		System.out.println("rate as per unit:3rs");
        		int charge=units*3;
        		System.out.println("bill:"+charge);
        	} else {
        		System.out.println("Invalid units");
        	}
        }
        case "Commercial"->{
         	System.out.println("enter your units:");
        	int units=sc.nextInt();
        	if(units<=100) {
        		System.out.println("rate as per unit:4rs");
        		int charge=units*4;
        		System.out.println("bill:"+charge);
        	}else if(units>100 && units<=300) {
        		System.out.println("rate as per unit:6rs");
        		int charge=units*6;
        		System.out.println("bill:"+charge);
        	} else if(units>300) {
        		System.out.println("rate as per unit:8rs");
        		int charge=units*8;
        		System.out.println("bill:"+charge);
        } else {
        	System.out.println("invalid units");
        }
        }
        default ->{
        	System.out.println("there is no connection type");
        }
        }
	}

}
