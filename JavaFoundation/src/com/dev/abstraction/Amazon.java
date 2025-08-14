package com.dev.abstraction;

abstract class Amazon {
	private double discount;
	
	public Amazon() {
		this.discount = 0.02; 
	}
	
	public double getDiscount() {
		return discount;
	}
	
	abstract void sellProduct(double price);
}

class AmazonSeller extends Amazon {
	private double sellerDiscount;
	
	public AmazonSeller(double sellerDiscount) {
		this.sellerDiscount = sellerDiscount;
	}

	@Override
	void sellProduct(double price) {
		double totalDiscount = getDiscount() + this.sellerDiscount;
		double amount = price - (price * totalDiscount);
		System.out.println("Amount after seller discount: " + amount);
	}
}

class AmazonPrimeSeller extends Amazon {
	private double sellerDiscount;
	private double primeDiscount;
	
	public AmazonPrimeSeller(double sellerDiscount, double primeDiscount) {
		this.sellerDiscount = sellerDiscount;
		this.primeDiscount = primeDiscount;
	}

	@Override
	void sellProduct(double price) {
		double totalDiscount = getDiscount() + this.sellerDiscount + this.primeDiscount;
		double amount = price - (price * totalDiscount);
		System.out.println("Amount after prime discount: " + amount);
	}
}