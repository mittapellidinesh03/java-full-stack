package com.corejava;

public class ConstructorPractice {
	 int id;
	 String name;
	 int age;
     public ConstructorPractice() {
		this(100);     
     }
     public ConstructorPractice(int id) {
    	 this(id,"krupakar");     
     }
     public ConstructorPractice(int id,String name) {
    	 this(id,name,22);     
     }
     public ConstructorPractice(int id,String name,int age) {
    	 this.id=id;
    	 this.name=name;
    	 this.age=age;
    	 System.out.println("four Arg Constructor called");
     }
     ConstructorPractice(ConstructorPractice c){
    	 this.id=c.id;
    	 this.name=c.name;
    	 this.age=c.age;
     }
     void display() {
    	 System.out.println("id:"+id);
    	 System.out.println("name:"+name);
    	 System.out.println("age:"+age);
     }
	public static void main(String[] args) {
      ConstructorPractice c = new ConstructorPractice();
      ConstructorPractice c2= new ConstructorPractice(c);
    System.out.println("****** person Detials*****");
      c.display();
      System.out.println("****** person Detials Copy*****");
      c2.display();
	}

}
