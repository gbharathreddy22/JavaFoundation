package com.dev.abstraction;

abstract class EmployeePayrollSystem {
	private double salary;
	int hrs;
	
	public double getSalary(double salary) {
		return salary;
	}
	
	abstract void calculateSalary(double salary);
}

class FullTimeEmployee extends EmployeePayrollSystem{
	
	

	@Override
	void calculateSalary(double salary) {
		double paySalary= 30* salary *10;
		System.out.println("Salary of the full time employee:"+ paySalary);
		
	}
	
}

class PartTimeEmployee extends EmployeePayrollSystem{
	
	private int hrs;
	private double salary;
	
	public PartTimeEmployee(int hrs) {
		this.hrs=hrs;
	}

	@Override
	void calculateSalary(double salary) {
		double paySalary= salary*hrs;
		System.out.println("Salary of the full time employee:"+ paySalary);

	}
	
}