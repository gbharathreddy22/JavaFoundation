package com.dev.collectionsdemo;

class Container<T>{
	T var;
	public void display() {
		System.out.println(var);
	}
	public T getVar() {
		return var;
	}
	public void setVar(T var) {
		this.var = var;
	}
	
}

class ContainerNumber<T extends Number>{
	//only numbers data typw will be taken such as int,float..etc ...other datatypes will not be allowed
	//upper bound restriction
	T var;
	public void display() {
		System.out.println(var);
	}
	public T getVar() {
		return var;
	}
	public void setVar(T var) {
		this.var = var;
	}
	
}

public class GenericsDemo1 {

	public static void main(String[] args) {
		Container<Integer> obj = new Container<>();
		obj.setVar(100);
		Integer var=obj.getVar();
		System.out.println(var);
		obj.display();
		
		Container<String> obj1 = new Container<>();
		obj1.setVar("100");
		String varStr=obj1.getVar();
		System.out.println(varStr);
		obj1.display();
		
		Employee emp1=new Employee(111,"Bhrath",45,4500.0);
		Container<Employee> empobj=new Container<>();
		empobj.setVar(emp1);
		Employee var2=empobj.getVar();
		System.out.println(var2);
		empobj.display();
		
		ContainerNumber<Integer> intobj = new ContainerNumber<>();
		intobj.setVar(1000);
		intobj.display();
		System.out.println(intobj.getVar());

		ContainerNumber<Double> doubleObj = new ContainerNumber<>();
		doubleObj.setVar(1000.0);
		doubleObj.display();
		System.out.println(doubleObj.getVar());

	}

}
