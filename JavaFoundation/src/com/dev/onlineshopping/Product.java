package com.dev.onlineshopping;

public class Product {
	
	int price;
	String name;
	int quantityAvailable;
	
	public void order() {
		System.out.println("Name of the product:" + name);
		System.out.println("Price of the object:" + price);
		System.out.println("Quantity Available:" + quantityAvailable);
	}
	
	public void changePrice() {
		System.out.println("Name of the Product:" + name);
		System.out.println("New price:" + price);
	}

}
