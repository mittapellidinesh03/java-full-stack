package com.logicalStatements;

import java.util.Scanner;

public class SwitchCase01 {

	public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       int jno=sc.nextInt();
       switch(jno) {
       case 7:
    	   System.out.println("Mahendra singh Dhoni");
    	   System.out.println("Great Cricket keeper");
    	   System.out.println("The Captain OG ");
    	   break;
       case 18:
    	   System.out.println("Virat kohli");
    	   System.out.println("Consistent King");
    	   break;
       case 45:
    	   System.out.println("Rohith Sharma");
    	   System.out.println("Great Captain");
    	   default:
    		   System.out.println("entered jersey number is invalid");
       }
       sc.close();
	}

}
