package com.corejava;

public class CopyConstructor {
	String pname;
	int pId;
	int price;
      public CopyConstructor(String pname,int pId,int price) {
    	  this.pname=pname;
    	  this.pId=pId;
    	  this.price=price;
	}
      public CopyConstructor(CopyConstructor c) {
    	  this.pname=c.pname;
    	  this.pId=c.pId;
    	  this.price=c.price;
	}
      void display() {
    	  System.out.println("productName:"+pname);
    	  System.out.println("productId:"+pId);
    	  System.out.println("price:"+price);
      }
	public static void main(String[] args) {
		CopyConstructor c1 = new CopyConstructor("laptop",1,50000);
		CopyConstructor c2 = new CopyConstructor(c1);
		System.out.println("******productDetails********");
		c1.display();
		System.out.println("******productDetailsCopy********");
		c2.display();
		
	}
}
