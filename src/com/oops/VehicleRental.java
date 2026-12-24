package com.oops;

abstract class RentVehicles {
	int vehicleId;
	String brand;
	double dailyRentCost;

	public RentVehicles(int vehicleId, String brand, double dailyRentCost) {
		super();
		this.vehicleId = vehicleId;
		this.brand = brand;
		this.dailyRentCost = dailyRentCost;
	}

	 public abstract void rentalCharges();
}

class Cars extends RentVehicles {
	public Cars(int vehicleId, String brand, double dailyRentCost) {
		super(vehicleId, brand, dailyRentCost);
	}

	public void rentalCharges() {
		double RentCarges = (dailyRentCost * 5) + 1000;
		System.out.println("Car RentalCharges:" + RentCarges);
	}
}
class Bikes extends RentVehicles {
	public Bikes(int vehicleId, String brand, double dailyRentCost) {
		super(vehicleId, brand, dailyRentCost);
	}

	public void rentalCharges() {
		double RentCarges = (dailyRentCost * 5) + 500;
		System.out.println("Bike RentalCharges:" + RentCarges);
	}
}
public class VehicleRental{
	public static void main(String[] args) {
		RentVehicles rv=new Cars(100,"maruthi suzuki",2000);
		rv.rentalCharges(); 
		RentVehicles rv1=new Bikes(200,"royalEnfield",1000);
		rv1.rentalCharges(); 
	}
}
