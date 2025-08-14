package com.dev.interfaces;

public class TestVehicle {

	public static void main(String[] args) {
		
		Bike b= new Bike("Bike",2003);
		b.insure();
		
		Car c= new Car("Car",2003);
		c.insure();

	}

}
