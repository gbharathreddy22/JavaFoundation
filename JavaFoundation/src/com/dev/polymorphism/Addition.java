package com.dev.polymorphism;

public class Addition {
	//non-static method overloading
	
	public int add(int x,int y) {
		return x+y;
	}
	public double add(int x,double y) {
		return x+y;
	}
	
	public int add(int x,int y,int z) {
		return x+y+z;
	}
	
	public String add(String x, int y) {
		return x+y;
	}
	
	//static method overloading

	public static void main(String[] args) {
		
		Addition a=new Addition();
		int res=a.add(10, 20);
		System.out.println(res);
		double res1 = a.add(10,20.45);
		System.out.println(res1);
		String res2 = a.add("Bharath", 10);
		System.out.println(res2);
		int res4 = a.add(2, 3,4);
		System.out.println(res4);

	}

}
