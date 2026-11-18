package com.oops;

class Fan implements SmartHome {

	@Override
	public void turnOn() {
		System.out.println("Fan is turn On");
	}

	@Override
	public void turnOff() {
		System.out.println("Fan is turn Off");
	}

}

class Light implements SmartHome  {

	@Override
	public void turnOn() {
		System.out.println("Light is turn On");
	}

	@Override
	public void turnOff() {
		System.out.println("Light is turn Off");
	}

}

class AC implements SmartHome {

	@Override
	public void turnOn() {
		System.out.println("Ac is turn On");
	}

	@Override
	public void turnOff() {
		System.out.println("Ac is turn Off");
	}

}

public class SmartDevices {

	public static void main(String[] args) {
		SmartHome sh=new Fan();
		sh.turnOn();
		sh.turnOff();
		sh.Brand();
		SmartHome sh1=new Light();
		sh1.turnOn();
		sh1.turnOff();
		sh1.Brand();
		SmartHome sh2=new AC();
		sh2.turnOn();
		sh2.turnOff();
		sh2.Brand();
		SmartHome.Quantity();
	}

}
