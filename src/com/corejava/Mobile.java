package com.corejava;

public class Mobile {
	static String MobileCompany;
	String brand;
	int price;
	String ram;
	String model;
	static byte b=125;
	short s=365;

	static void method() {
		System.out.println(MobileCompany);
		
	}

	public static void main(String[] args) {
		Mobile m = new Mobile();
		Mobile m1 = new Mobile();
		Mobile m2 = new Mobile();
		MobileCompany = "Xiaomi";
		method();
		m.brand = "redmi";
		m.price = 25000;
		m.ram = "8gb";
		m.model = "14C";
		System.out.println("brand:" + m.brand);
		System.out.println("price:" + m.price);
		System.out.println("ram:" + m.ram);
		System.out.println("model:" + m.model);
		m1.brand = "Xiaomi";
		m1.price = 30000;
		m1.ram = "8gb";
		m1.model = "14T";
		System.out.println("brand:" + m1.brand);
		System.out.println("price:" + m1.price);
		System.out.println("ram:" + m1.ram);
		System.out.println("model:" + m1.model);

		m2.brand = "poco";
		m2.price = 22000;
		m2.ram = "8gb";
		m2.model = "F7";
		System.out.println("brand:" + m2.brand);
		System.out.println("price:" + m2.price);
		System.out.println("ram:" + m2.ram);
		System.out.println("model:" + m2.model);
		System.out.println(b);
		

	}

}
