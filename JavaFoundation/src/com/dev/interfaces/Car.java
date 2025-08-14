package com.dev.interfaces;

public class Car extends Vehicle implements Insurable{

	public Car(String vehicle, int year) {
		super(vehicle, year);
	}

	@Override
	public void insure() {
		System.out.println("Car Insurance");
		
	}

}
