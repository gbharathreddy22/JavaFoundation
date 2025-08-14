package com.dev.bankacc;

public class StudentRecords {
	
	String studentName;
	int age;
	String major;
	
	public StudentRecords() {
		System.out.println("This is default record");
	}
	
	public StudentRecords(String name) {
		this.studentName=name;
	}
	
	public StudentRecords(String name,int age) {
		this(name);
		this.age=age;
	}
	
	public StudentRecords(String name,int age, String major) {
		this(name,age);
		this.major=major;
	}
	
	public void studentDetails() {
		System.out.println("Students Record");
		System.out.println("Name : "+ this.studentName+"   Age:"+this.age+"   Major:"+this.major);
	}

	public static void main(String[] args) {
		StudentRecords rec=new StudentRecords();
		rec.studentDetails();
		
		StudentRecords rec1=new StudentRecords("Bharath");
		rec1.studentDetails();
		
		StudentRecords rec2=new StudentRecords("Bharath",22);
		rec2.studentDetails();
		
		StudentRecords rec3=new StudentRecords("Bharath",22,"CSE");
		rec3.studentDetails();

	}

}
