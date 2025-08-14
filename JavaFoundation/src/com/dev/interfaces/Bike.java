package com.dev.interfaces;

public class Bike extends Vehicle implements Insurable{

	public Bike(String vehicle, int year) {
		super(vehicle, year);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void insure() {
		System.out.println("Bike Insurance");
		
	}

}
