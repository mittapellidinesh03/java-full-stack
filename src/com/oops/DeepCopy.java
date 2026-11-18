package com.oops;

class Address1 {
	String city;

	public Address1(String city) {
		this.city = city;
	}
}

class Product implements Cloneable {
	int pid;
	String pname;
	double price;
	Address1 address;

	public Product(int pid, String pname, double price, Address1 address) {
		this.pid = pid;
		this.pname = pname;
		this.price = price;
		this.address = address;
	}

	public Product(Product p) {
		this.pid = p.pid;
		this.pname = p.pname;
		this.price = p.price;
		this.address = new Address1(p.address.city);
	}
}

public class DeepCopy {

	public static void main(String[] args) {

		Address1 add = new Address1("hyd");
		Product p = new Product(1, "Krupakar", 10000, add);
		System.out.println(p.pid);
		System.out.println(p.pname);
		System.out.println(p.price);
		System.out.println(p.address.city);

		Product p1 = new Product(p);
		
		System.out.println(p1.pid);
		System.out.println(p1.pname);
		System.out.println(p1.price);
		System.out.println(p1.address.city);
		p1.address.city = "knr";
		System.out.println("After Modification");
		System.out.println(p.address.city);
		System.out.println(p1.address.city);
	}

}
