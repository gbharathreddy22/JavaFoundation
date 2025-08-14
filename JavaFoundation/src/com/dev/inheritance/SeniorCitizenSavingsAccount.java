package com.dev.inheritance;
//multilevel inheritance -- > SeniorCitizenSavingsaccount extends Savings account, Savings account extends Account
public class SeniorCitizenSavingsAccount extends SavingsAccount {

	private double additionInterest;
	
	public SeniorCitizenSavingsAccount(String accountNumber, double balance, double interestRate, double additionInterest) {
		super(accountNumber, balance, interestRate);
		this.additionInterest=additionInterest;
	}
	public void scInterest() {
		double interest=getBalance()* (additionInterest) /100;
		deposit(interest);
	}

}
