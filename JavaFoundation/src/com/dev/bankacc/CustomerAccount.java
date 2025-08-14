package com.dev.bankacc;

public class CustomerAccount {
	
	String accName;
	double deposit;
	
	public CustomerAccount() {
		System.out.println("This is the default account");
	}
	
	public CustomerAccount(String accName) {
		this.accName=accName;
	}
	
	public CustomerAccount(String accName,double deposit) {
		this(accName);
		this.deposit=deposit;
	}
	
	public void accStatus() {
		System.out.println("Account creation Successfull: Name -"+this.accName+" Deposit -"+this.deposit);
	}
	
	public static void main(String[] args) {
		
		CustomerAccount acc= new CustomerAccount();
		acc.accStatus();
		
		CustomerAccount acc1= new CustomerAccount("Bharath");
		acc1.accStatus();
		
		CustomerAccount acc2= new CustomerAccount("Bharath",20000);
		acc2.accStatus();
		
	}
}
