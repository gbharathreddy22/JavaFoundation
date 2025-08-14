package com.dev.inheritance;
//hierarchial inheritance as both the classes share the same super class 
public class OverDraftAccount extends Account{
	
	 private double overDraftLimit;
	 public OverDraftAccount(String accountNumber, double balance,double overDraftLimit) {
		super(accountNumber, balance);
		this.overDraftLimit=overDraftLimit;
	}
	 
	 public double getoverDraftLimit() {
		 return overDraftLimit;
	 }
	 
	// @override
	 public void withDraw(double amount) {
		 if (amount>0 && amount <= getBalance() + overDraftLimit) {
			 super.withDraw(amount);
		 }
	 }

}
