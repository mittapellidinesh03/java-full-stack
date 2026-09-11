package com.corejava;

import java.util.Scanner;

public class MethodType3 {
	static int method1() {
		int a = 10;
		int b = a - 5;
		int c = a + b;
		System.out.println(c);
		return c;
	}

	static float method2() {
		System.out.println(method1());
		return method1();
	}

	static Integer method3() {
		Integer i = 10;
		int b = (int) i;
		System.out.println(b);
		return b;
	}

	static float method4() {
		float n = 34.5f;
		int a = (int) n;
		System.out.println(n);
		return n;
	}

	static boolean method5() {
		int a = 24;
		if (a % 2 == 0)
			System.out.println("a is:" + true);
		else
			System.out.println(false);
		return true;
	}

	static double method6() {
		int sum = 0;
		for (int i = 0; i <= 10; i++) {
			sum = sum + i;
		}
		System.out.println(sum);
		return sum;
	}

	static double method7() {
		double b = -123.55;
		int d = (int) b;
		if (d > 0)
			System.out.println("positive");
		else if (d < 0)
			System.out.println("negative");
		else
			System.out.println("zero");
		return d;
	}

	static int method8() {
		int a = 10;
		int b = 12;
		int c = 15;
		if (a > b && a > c)
			System.out.println(a);
		else if (b > c)
			System.out.println(b);
		else
			System.out.println(c);
		return c;
	}

	static float method9() {
		float f = 22.5f;
		int i = (int) f;
		int a = 345;
		if (a < i) {
			System.out.println(a);
		} else
			System.out.println(i);
		return i;
	}

	static int method10() {
		int a = 2273765;
		if (a % 5 == 0)
			System.out.println("divisible by 5 is=" + a);
		else
			System.out.println("not divisible by 5=" + a);
		return a;
	}

	static double method11() {
		int a = 25;
		double b = 30;
		double c = (float) (a + b);
		System.out.println(c);
		return c;
	}

	static double method12() {
		String holder = "Dinesh";
		double accountNo = 12400467788.0;
		double balance = 100000;
		System.out.println(holder);
		System.out.println(accountNo);
		System.out.println(balance);
		return balance;
	}

	static double method13() {
		int experience = 3;
		double salary = 100000;
		double annualSalary = salary * 12;
		System.out.println(experience);
		System.out.println(salary);
		System.out.println(annualSalary);

		return salary * 12;

	}

	static int price = 15000;
	static int quantity = 4;
	static int Discount = 8000;

	static float method14(int price, int quantity) {

		int total = (quantity * price);
		return total;

	}

	static int method15(int total, int Discount) {
		int finalPrice = total - Discount;
		System.out.println("**********");
		System.out.println(total);

		return finalPrice;
	}

	static void method16(int price, int quantity, int Discount) {
		method14(price, quantity);
		method15(quantity, Discount);
		System.out.println("*****------------------------*****");
		System.out.println(price);
		System.out.println(quantity);
		System.out.println(Discount);
		System.out.println(method14(price, quantity));
		System.out.println(method15(quantity, Discount));
	}

	static double method17() {
		double amount = 234000.0;
		double intrest = 34000;
		double total = amount + intrest;
		System.out.println(total);
		return total;
	}

	static int total;

	static int method18() {
		int ticketPrice = 200;
		int tickets = 20;
		total = ticketPrice * tickets;
		String movieName = "Paradise";
		System.out.println("Movie Name:" + movieName);
		System.out.println("Amount:" + total);
		return total;
	}

	static double gst;

	static double method19() {

		gst = 720;
		System.out.println("GST:" + gst);
		return gst;
	}

	static double method20() {
		double finalAmount = total + gst;
		System.out.println("Final Amount:" + finalAmount);
		return finalAmount;
	}
	static int units;
	static int Bill;
	static double method21() {
		units=250;
		if(units==0 && units<=100)
		Bill=units * 2;;
		if (units>100 && units<200)
			Bill=units*3;
		
		else
			Bill=units*5;
		return Bill;
	}
	static double method22() {
		
		System.out.println("Bill:"+Bill);
		return Bill;
	}
	static int RechargeAmount;
	static String method23() {
		String C_Name="Krupakar";
		long M_No=8309064867l;
		System.out.println("Customer:"+C_Name);
		System.out.println("mobile:"+M_No);
		return C_Name;
	}
	static double method24() {
		int gst=2;
		double finalRechargeAmount=gst+RechargeAmount;
		System.out.println("totalAount:"+finalRechargeAmount);
		return finalRechargeAmount;
	}
// rectangle with length breadth area perimeter
// ATM pin status name holder intrest balance
// Shopping Cart item price quantity DeliveryCharge Final Amount

 static double method25() {
	 double b=24;
	 int  h=10;
	 double area=0.5*b*h;
	 System.out.println("Area:"+area);
	 return area;
 }
 static double method26() {
	 float l=20;
	 float b=23;
	 double Perimeter=l*b;
	 System.out.println("perimeter:"+Perimeter);
	 return Perimeter;
 }
 static double method27() {
	 int pin= 0000;
	 String HolderName="Sanjay";
	 String Status= "Active";
	  double intrest=10;
	  double EMI=15000*(intrest/100);
	  System.out.println("PIN NO:"+pin);
	  System.out.println("Holder Name"+HolderName);
	  System.out.println("Status:"+Status);
	  System.out.println("Intrest:"+intrest);
	  System.out.println("EMI:"+EMI);
	 return EMI;
 }
 static float method28() {
	 String item="Laptop";
	 int quantity=4;
	 float price=58000;
	 float Amount=quantity*price;
	 int delivery_charges=545;
	 double FinalAmount=Amount+delivery_charges;
	 System.out.println("item:"+item);
	 System.out.println("quantity:"+quantity);
	 System.out.println("price:"+price);
	 System.out.println("Amount:"+Amount);
	 System.out.println("delivery charges:"+delivery_charges);
	 System.out.println("Final Amount:"+FinalAmount);
	 return Amount;
 }
//cricket matches wickets runs avg runs category avg>=50 excellent,avg>=30 good,else needImprove 
//loan customer name total emi intrest
 static int method29() {
	 int matches=3;
	 int runs1=10;
	 int runs2=40;
	 int runs3=20;
	 int avgRuns=(runs1+runs2+runs3)/matches;
	 if(avgRuns>=70) {
		 System.out.println("excellent batting");
	 }
	 else if(avgRuns>=40 & avgRuns<=70) {
		 System.out.println("good Batting");
	 }
	 else
		 System.out.println("Need To Improve");
		 return avgRuns;
 }
 static double method30() {
	 String name="krupakar";
	 int amount=10000;
	 int time=2;
	 double intrest=(amount*3*time)/100;
	 double Total=intrest+amount;
	 int months=time*12;
	 double EMI=Total/months;
	 System.out.println("intrest:"+intrest);
	 System.out.println("total:"+Total);
	 System.out.println("EMI:"+EMI);
	 return EMI;
 }
	public static void main(String[] args) {
		MethodType3 m1 = new MethodType3();
		Scanner sc=new Scanner(System.in);  
		method1();
		method2();
		method3();
		method4();
		method5();
		method6();
		method7();
		method8();
		method9();
		method10();
		method11();
		method12();
		method13();

		MethodType3.method16(price, quantity, Discount);
		method17();
		method18();
		method19();
		method20();
		method21();
		method22();
		method23();
		System.out.println("Select Recharge Amount:");
	      int r =sc.nextInt();
	      RechargeAmount=r;
		method24();
		method25();
		method26();
		method27();
		method28();
		method29();
		method30();
		
		
		}

}
