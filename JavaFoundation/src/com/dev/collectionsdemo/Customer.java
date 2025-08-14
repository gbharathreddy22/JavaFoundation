package com.dev.collectionsdemo;

public class Customer {
	
	private String custName;
	private int custId;
	public Customer( int custId,String custName) {
		super();
		this.custName = custName;
		this.custId = custId;
	}
	public String getCustName() {
		return custName;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}
	public int getCustId() {
		return custId;
	}
	public void setCustId(int custId) {
		this.custId = custId;
	}
	
	

}
