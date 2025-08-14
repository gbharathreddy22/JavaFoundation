package com.dev.modifiers;

public class NestedClassDemo {
	
	String msg="Im a nested class";
	
	public class InnerClass{
		
		public void print() {
			System.out.println("Im a inner class");
			System.out.println("The nested class message is :" + msg);
		}
		
	}
	
	public static class StaticInnerClass{
		public void print() {
			System.out.println("Im a Static inner class");
			//System.out.println("The nested class message is :" + msg);
			//msg will generate error as it is not a static 
}
		
	}

	public static void main(String[] args) {
		NestedClassDemo outer = new NestedClassDemo();
		System.out.println(outer.msg);
		
		NestedClassDemo.InnerClass obj = outer.new InnerClass();
		obj.print();
		
		NestedClassDemo.StaticInnerClass obj1 =new NestedClassDemo. StaticInnerClass();
		obj1.print();
		

	}

}
