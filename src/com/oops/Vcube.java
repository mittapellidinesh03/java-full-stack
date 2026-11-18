package com.oops;

class Device {
	private String Brand;
	private double Price;

	public String getBrand() {
		return Brand;
	}

	public void setBrand(String brand) {
		Brand = brand;
	}

	public double getPrice() {
		return Price;
	}

	public void setPrice(double price) {
		Price = price;
	}

	void displayDetails() {
		System.out.println();
	}

}

class Laptop extends Device {
	String Ram="16GB";
	String Proccessor="intel core i7";

	void CunIDE() {

	}

	void compilecode() {

	}

	@Override
	void displayDetails() {
		  setBrand("MSI");
	      setPrice(65000);
	      System.out.println("Brand:"+getBrand());
	      System.out.println("Price:"+getPrice());
	      System.out.println("Ram of laptop:"+Ram);
	      System.out.println("Proccessor of laptop:"+Proccessor);

	}
}

class Mobile extends Device {
	String camera= "108 MP";
	String battery="5500 mAh";

	void makeCall() {

	}

	void takePhoto() {

	}

	@Override
	void displayDetails() {
		   setBrand("Redmi");
		      setPrice(25000);
		      System.out.println("Mobile Brand:"+getBrand());
		      System.out.println("Mobile Brand:"+getPrice());
		      System.out.println("camera of Mobile:"+camera);
		      System.out.println("Battery of Mobile:"+battery);
	}
}

public class Vcube {

	public static void main(String[] args) {
      Device d1 = new Laptop();
      Device d2 = new Mobile();
      d1.displayDetails();
      System.out.println("--------========---------");
      d2.displayDetails();
    
   
	}

}
