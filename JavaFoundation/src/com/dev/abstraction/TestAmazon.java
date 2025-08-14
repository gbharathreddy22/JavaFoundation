package com.dev.abstraction;

public class TestAmazon {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Seller");
        AmazonSeller seller = new AmazonSeller(0.10); 
        seller.sellProduct(100.0);
        System.out.println();

        
        System.out.println("Prime");
        AmazonPrimeSeller primeSeller = new AmazonPrimeSeller(0.10, 0.05);
        primeSeller.sellProduct(100.0);
        System.out.println();
	}

}