package com.dev.modifiers;


class Demo{
	
	Demo(){
		System.out.println("Im a default constructor");
	}
	int var;
	void method1() {
		System.out.println("Im a default non-static method");
	}
	
	public static void method2() {
		System.out.println("Im a default static method");

	}
}

public class DefaultAM {
	public static void main(String[] args) {
		Demo demoObj=new Demo();
		demoObj.var=10;
		demoObj.method1();
		Demo.method2();
	}
}
