package com.oops;

class Vehicle {
	private int vehicleNo;
	private String brand;
	private double RentPerDay;

	public int getVehicleNo() {
		return vehicleNo;
	}

	public void setVehicleNo(int vehicleNo) {
		this.vehicleNo = vehicleNo;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public double getRentPerDay() {
		return RentPerDay;
	}

	public double setRentPerDay(double rentPerDay) {
		RentPerDay = rentPerDay;
		return rentPerDay;
	}

	 void CalculateRent() {
		System.out.println("Calculate Rent");
	}
}

class Car extends Vehicle {
	@Override
       public  void CalculateRent() {
		Vehicle v = new Vehicle();
		int days = 2;
		
		v.setVehicleNo(5628);
		v.setBrand("fortuner");
		double Rent= v.setRentPerDay(500);
		System.out.println("Car Vehicle Number:" + v.getVehicleNo());
		System.out.println("Car Brand:" + v.getBrand());

		double Calculation = days * Rent ;
		System.out.println("Car Rental Charges per "+days+" days:" + Calculation);
	}

}

class Bike extends Vehicle {
	@Override
	public void CalculateRent() {
		Vehicle v = new Vehicle();
		int days = 3;
		v.setVehicleNo(7568);
		v.setBrand("Royal Enfield");
		double Rent =v.setRentPerDay(500);
		System.out.println("Bike Vehicle Number:" + v.getVehicleNo());
		System.out.println("Bike Brand:" + v.getBrand());

		double Calculation = days * Rent;
		System.out.println("bike Rental Charges per "+days+" days:" + Calculation);
	}

}
public class VehicleRentalSystem {

	public static void main(String[] args) {
		Vehicle v1 = new Car();
		v1.CalculateRent();
		System.out.println("---------------------------------");
		Vehicle v2=new Bike();
		v2.CalculateRent();
	}
}
