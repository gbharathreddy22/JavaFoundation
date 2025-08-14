package com.dev.interfaces;

public class HDFCBank implements Bank,RBI{

	@Override
	public void credit() {
		System.out.println("HDFC credit method");
		
	}

	@Override
	public void debit() {
		System.out.println("HDFC debit method");
		
	}

	@Override
	public void calcInterest() {
		System.out.println("HDFC calcInterest method");
		
	}
	
	public void fundTxnNEFT() {
		System.out.println("HDFC Fund Transfer method");
	}
	public void payUtilityBill() {
		System.out.println("HDFC payUtility method");
	}
	
	public void checkMinBalance() {
		System.out.println("The minimum balance is :"+minBalance);
	}

	@Override
	public void guidelines() {
		System.out.println("HDFC guidelines");
		
	}

	@Override
	public void fiGuidelines() {
		System.out.println("Financial guidelines");
	}

}
