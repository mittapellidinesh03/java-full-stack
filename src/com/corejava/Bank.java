package com.corejava;

public class Bank {
     int AccNo;
     String name;
     int bal;
     static String bank;
     static int accounts=0;
     static {
    	bank="SBI";
     }
     static void displayBank(){
    	 System.out.println("bank:"+bank);
    	 System.out.println("accounts:"+accounts);
    	 
     }
     {
    	 accounts++;
     }
    void displayAccount(){
    	 System.out.println("AccNo:"+AccNo);
    	 System.out.println("Name:"+name);
    	 System.out.println("balance:"+bal);
     }
	public static void main(String[] args) {
      Bank b=new Bank();
      b.AccNo=100;
      b.name="ram";
      b.bal=1234567;
      Bank b1=new Bank();
      b1.AccNo=200;
      b1.name="sam";
      b1.bal=987654;
      b.displayAccount();
      b1.displayAccount();
      displayBank();
	}

}
