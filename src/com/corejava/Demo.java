package com.corejava;
class A
{
	B b;
 @Override
protected void finalize(){
	 System.out.println("finalize method called from B");
 }
}
 class B
 {
 	A a;
  @Override
 protected void finalize(){
 	 System.out.println("finalize method called from A");
  }
 }
  public class Demo{
	  public static void main(String [] args)
	  {
		  System.out.println("main method strarted ");
		  A obj1=new A();
		  B obj2=new B();	  
		 obj1.b=obj2;
		 obj2.a=obj1;
		 obj1=null;
		 obj2=null;
		 System.gc();	  
		 System.out.println("main method ended");
	  }
  }