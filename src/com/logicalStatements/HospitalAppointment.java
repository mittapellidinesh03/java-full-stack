package com.logicalStatements;

import java.util.Scanner;

public class HospitalAppointment {
	 static Scanner sc=new Scanner(System.in);
       static void availability(int type) {
    	  System.out.println("Regular type");
    	  System.out.println("1.Available");
    	  System.out.println("2.Not Available");
    	  System.out.println("Enter Availability:");
    	  int Availabilty=sc.nextInt();
    	  if(Availabilty==1)
    		  System.out.println("Regular Appointment Confirmed");
      else if(Availabilty==2)
    	  System.out.println("Please select Another Slot");
      else
    	  System.out.println("Invalid Availability");
      }
      public static void availability2() {
    	  System.out.println("Emergency type");
    	  System.out.println("1.Available");
    	  System.out.println("2.Not Available");
    	  System.out.println("Enter Availability:");
    	  int Availabilty=sc.nextInt();
    	  if(Availabilty==1)
    		  System.out.println("Emergency Appointment Confirmed");
      else if(Availabilty==2)
    	  System.out.println("Emergency slot not Available");
      else
    	  System.out.println("Invalid Availability");
      }
	public static void main(String[] args) {
    System.out.println("Enter your Age:");
    int age=sc.nextInt();
    if(age<=0) {
    	System.out.println("Invaid Age");
    } else if(age>=18) {
    	 System.out.println("1.Regular");
    	 System.out.println("2.Emergency");
    	 System.out.println("Enter Patient Type:");
    	 int type=sc.nextInt();
    	
    	 if(type==1) {
    		 availability(type);
    	 } else if(type==2) {
    		 availability2();
    	 } else {
    		 System.out.println("Invalid Patient Type");
    	 }
    }
	}

}
