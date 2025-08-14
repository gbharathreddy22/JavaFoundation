package com.dev.collectionsdemo;


class GenericClass<T>{
	//if T is integer then a and b should also be integers
	public void display(T a,T b) {
		System.out.println("The output is : " +a+b);
	}
}

interface GenericInterface<T>{
	T concat(T a, T b);
}

class TestGenericInterfaceInt implements GenericInterface<Integer>{

	@Override
	public Integer concat(Integer a, Integer b) {
		return a+b;
	}
	
}

class TestGenericInterfaceStr implements GenericInterface<String>{

	@Override
	public String concat(String a, String b) {
		// TODO Auto-generated method stub
		return a+b;
	}

	
}

class TestGenericInterfaceEmp implements GenericInterface<Object>{

	@Override
	public Object concat(Object a, Object b) {
		return null;
	}
	
}

public class GenericsDemo {

	public static void main(String[] args) {
		GenericClass<Integer> obj = new GenericClass<>();
		obj.display(10, 20);
		
		GenericClass<String> obj1 = new GenericClass<>();
		obj1.display("Bharath", "Good");
		
		TestGenericInterfaceInt obj2 = new TestGenericInterfaceInt();
		System.out.println(obj2.concat(10, 20));
		
		TestGenericInterfaceStr obj3 = new TestGenericInterfaceStr();
		System.out.println(obj3.concat("Bharath", "Deloitte"));
		
		Employee emp1=new Employee(111,"Bhrath",45,4500.0);
		Employee emp2=new Employee(222,"Bharath",60,45000.0);
		
		TestGenericInterfaceEmp obj4 = new TestGenericInterfaceEmp();
		System.out.println(obj4.concat(emp1, emp2));
	}

}
