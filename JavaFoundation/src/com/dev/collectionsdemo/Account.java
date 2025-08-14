package com.dev.collectionsdemo;

public class Account {
	
	private int accNum;
	private double balance;
	public Account(int accNum, double balance) {
		super();
		this.accNum = accNum;
		this.balance = balance;
	}
	public int getAccNum() {
		return accNum;
	}
	public void setAccNum(int accNum) {
		this.accNum = accNum;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	

}
