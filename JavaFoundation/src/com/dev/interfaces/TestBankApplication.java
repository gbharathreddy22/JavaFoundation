package com.dev.interfaces;

public class TestBankApplication {
	
	public static void main(String[] args) {
		HDFCBank hdfc=new HDFCBank();
		hdfc.credit();
		hdfc.debit();
		hdfc.calcInterest();
		hdfc.fundTxnNEFT();
		hdfc.guidelines();
		
		ICICIBank icici = new ICICIBank();
		icici.credit();
		icici.calcInterest();
		
		Bank.staticMethodDemo();
		
		//upcasting
		Bank hdfc2=new HDFCBank();
		hdfc2.credit();
		hdfc2.debit();
		hdfc2.calcInterest();
	}
}
