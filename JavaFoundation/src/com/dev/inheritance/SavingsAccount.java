package com.dev.inheritance;

public class SavingsAccount extends Account{
	private double interestRate;
	
	public SavingsAccount(String accountNumber, double balance,double interestRate) {
		super(accountNumber, balance);
		this.interestRate=interestRate;
	}

	public double getInterestRate() {
		return interestRate;
	}
	
	//if the variables have same variable name, then use the this.varibale name to use the varibale of the child class 
	// and use super.variable name to use the variable of the parent class.
	public void addInterest() {
		double interest = getBalance() * interestRate /100;
		deposit(interest);
	}
	
}
