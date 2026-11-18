package com.oops;

class Delivery {
	int DeliveryId;
	String PartnerName;
	int Distance;

	Delivery(int DeliveryId, String PartnerName, int Distance) {
		this.DeliveryId = DeliveryId;
		this.PartnerName = PartnerName;
		this.Distance = Distance;
	}

	public double calculateDeliveryCharge() {

		return 0;
	}
}

class BikeDelivery extends Delivery {
	BikeDelivery(int DeliveryId, String PartnerName, int Distance) {
		super(DeliveryId, PartnerName, Distance);
	}

	public double calculateDeliveryCharge() {

		double Charge= Distance * 10;
		System.out.println("DeliveryId:"+DeliveryId);
		System.out.println("PartnerName:"+PartnerName);
		System.out.println("Distance Charge:"+ Charge);
		return Charge;
	}

}

class CycleDelivery extends Delivery {
	CycleDelivery(int DeliveryId, String PartnerName, int Distance) {
		super(DeliveryId, PartnerName, Distance);
	}

	public double calculateDeliveryCharge() {

		double Charge= Distance * 5;
		System.out.println("DeliveryId:"+DeliveryId);
		System.out.println("PartnerName:"+PartnerName);
		System.out.println("Distance Charge:"+ Charge);
		return Charge;
	}

}

class ExpressDelivery extends Delivery {
	ExpressDelivery(int DeliveryId, String PartnerName, int Distance) {
		super(DeliveryId, PartnerName, Distance);
	}

	public double calculateDeliveryCharge() {

		double Charge= Distance * 20;
		System.out.println("DeliveryId:"+DeliveryId);
		System.out.println("PartnerName:"+PartnerName);
		System.out.println("Distance Charge:"+ Charge);
		return Charge;
	}

}

public class FoodDelivery {

	public static void main(String[] args) {
	   
		BikeDelivery b=new BikeDelivery(100,"Krupakar", 10);
		b.calculateDeliveryCharge();
		System.out.println("=========================");
		CycleDelivery c=new CycleDelivery(200,"Manoj",20);
		c.calculateDeliveryCharge();
		System.out.println("=========================");
		ExpressDelivery e = new ExpressDelivery(300,"DInesh", 30);
		e.calculateDeliveryCharge();
		

	}

}
