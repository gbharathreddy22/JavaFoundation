package com.dev.inheritance;

public class TestBankApplication {

	public static void main(String[] args) {
		SavingsAccount sAccount = new SavingsAccount("SA1001",50000.0,5.0);
		sAccount.deposit(2000.0);
		System.out.println(sAccount.getBalance());
		sAccount.addInterest();
		System.out.println(sAccount.getBalance());
		sAccount.withDraw(25000);
		System.out.println(sAccount.getBalance());
		
		
		OverDraftAccount odAccount=new OverDraftAccount("OD2003",20000.0,1000.0);
		System.out.println("The overdraft limit is :"+ odAccount.getoverDraftLimit());
		odAccount.withDraw(25000.0);
		System.out.println(sAccount.getBalance());
		
		//upcasting
		//to execute the method of superclass instead of child class .. we have method called upcasting
		Account odAccount1=new OverDraftAccount("OD2005",1000.0,1000.0);
		odAccount1.withDraw(500.0);
		
		SeniorCitizenSavingsAccount obj=new SeniorCitizenSavingsAccount("SA1001",50000.0,5.0,2.0);
		obj.addInterest();
		System.out.println(sAccount.getBalance());
		
	}

}
