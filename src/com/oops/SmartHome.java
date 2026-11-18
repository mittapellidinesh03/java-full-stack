package com.oops;

public interface SmartHome {

	public void turnOn();
	public void turnOff();
	default void Brand() {
		System.out.println("Brand:LG");
	}
	static void Quantity() {
		System.out.println("5");
	}
}
