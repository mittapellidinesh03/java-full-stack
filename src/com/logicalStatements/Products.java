package com.logicalStatements;

import java.util.Scanner;

public class Products {
	String ProductName;
	float Price;
	int Quantity;
	public Products() {
	}

	Products(String ProductName, float Price, int Quantity) {
		this.ProductName = ProductName;
		this.Price = Price;
		this.Quantity = Quantity;
	}

	void main() {
		Scanner sc = new Scanner(System.in);
			float bill=0;
		for(int i=1;i<=5;i++) {
			System.out.println("enter the product "+i+" details");
			System.out.println("enter the product name:");
			ProductName =sc.next();
			System.out.println("enter price of product:");
			 Price =sc.nextFloat();
			System.out.println("Enter Quantity of product:");
			Quantity=sc.nextInt();
			Products p1 = new Products(ProductName,Price,Quantity);
			bill=bill+(Price*Quantity);
		}
		System.out.println("bill:"+bill);
		if(bill>5000) {
			float discount=bill*(10f/100f);
			System.out.println("discount:"+discount);
			float finalBill=bill-discount;
			System.out.println("Final Bill including discount : "+finalBill);
		}
	}

}
