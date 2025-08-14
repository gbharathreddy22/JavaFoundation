package com.dev.stringreferencedatatype;

public class Car {
	
	private String company;
	private String model;
	private String engineVersion;
	private String carType;
	
	Car( String company){
		this.company=company;
	}
	Car(String company,String carType){
		this(company);
		this.carType=carType;
	}
	Car(String engineVersion,String carType,boolean hasEngineType){
		this.engineVersion=engineVersion;
		this.carType=carType;
	}
	
	@Override
	public String toString() {
		return "Car " + "Company = "+ company + "Model = "+ model+ "Engine Version = "+engineVersion + "Car Type = "+carType;
	}

	public static void main(String[] args) {
		
		Car c = new Car("Toyota");
		Car c1=new Car("Honda","SUV");
		Car c2 = new Car("B6","SUV",true);
		
		System.out.println(c.toString());
		System.out.println(c1.toString());
		System.out.println(c2.toString());
		
		System.out.println(c2);  //tostring is not explicitly required
		

	}

}
