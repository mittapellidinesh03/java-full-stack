package com.corejava;

public class ThisOfSuperOf {
	int id;
	String name;
	
      public ThisOfSuperOf() {
		this(101);
	}
      public ThisOfSuperOf(int id) {
    	  this(id,"Dinesh");
      }
      public ThisOfSuperOf(int id,String name) {
    	  this.id=id;
    	  this.name=name;
    	  System.out.println("id:"+id);
    	  System.out.println("name:"+name);
      }
	public static void main(String[] args) {
     ThisOfSuperOf t = new ThisOfSuperOf();
	}
}
class ChildThisOfSuperOf{
	public ChildThisOfSuperOf() {
		super();
		System.out.println("no arg constructor");
	}
	public static void main(String[] args) {
		ChildThisOfSuperOf c = new ChildThisOfSuperOf();
	}
}
