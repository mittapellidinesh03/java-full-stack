package com.logicalStatements;

import java.util.Scanner;

public class FoodOrderigSystem {

	public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("1-Pizza --> 200");
    System.out.println("2-burger -->120");
    System.out.println("3-Biryani -->180");
    System.out.println("4-Noodles -->100");
    int Totalprice;
    int pizzaBill=0;
    int BurgerBill=0;
    int BiryaniBill=0;
    int NoodlesBill=0;
    
    
    String yn="";
    do {
    System.out.println("Enter  a item:");
    int item=sc.nextInt();
    
    switch(item){
    case 1->{
        System.out.println("enter Pizza Quantity:");
        int qty=sc.nextInt();
        int pizzaPrice=200;
        pizzaBill= pizzaPrice*qty;
        System.out.println("Pizza Bill:"+pizzaBill);
    }
    case 2->{
        System.out.println("enter Burger Quantity:");
        int qty=sc.nextInt();
        int BurgerPrice=120;
        BurgerBill= BurgerPrice*qty;
        System.out.println("Burger Bill:"+BurgerBill);
    }
    case 3->{
        System.out.println("enter Biryani Quantity:");
        int qty=sc.nextInt();
        int BiryaniPrice=180;
        BiryaniBill= BiryaniPrice*qty;
        System.out.println("Biryani Bill:"+BiryaniBill);
    }
    case 4->{
        System.out.println("enter Noodles Quantity:");
        int qty=sc.nextInt();
        int NoodlesPrice=100;
        NoodlesBill= NoodlesPrice*qty;
       System.out.println("Noodles Bill:"+NoodlesBill);;
    }
    default->System.out.println("Entered Item is not Available..");
       
    }
    System.out.println("Do you want to continue item click Y or for Exit click N");
    yn=sc.next();
    } while(yn.equalsIgnoreCase("y"));
    System.out.println("Exit for Food Items");
    Totalprice=pizzaBill+BurgerBill+BiryaniBill+NoodlesBill;
    System.out.println("Total Price:"+Totalprice);
    
	}

}
