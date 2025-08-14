package com.dev.stringreferencedatatype;

public class WrapperClassDemo {
	
	//Primitive data types :
		// Byte,short,int,long,float,double,char & boolean
	// corresponding classes matching to each primitive datatype
		//Wrapper classes : Byte,Short,Integer,Long,Float,Double,Character,Boolean
	
	//each primitive type has its on wrapperclass and when we need to use the object reference of the data type instead of variable then we use this wrapper classes
	
	//boxing : convert the primitive data type to an object reference datatype
	//unboxing : convert the object reference data type to a primitive data type
	
	public static void main(String[] args) {
		
		int i=10; //i is a variable
		Integer i2 = new Integer(i); //i2 is an object and this method is called auto boxing;
		
		System.out.println(i2);
		String str=i2.toString();
		System.out.println(str);
		
		
		int intValue=i2.intValue(); // unboxing
		System.out.println(intValue);
		
		int i3=i2; //unboxing
		System.out.println(i3);
		
		int int1=Integer.parseInt("1234");
		System.out.println(int1);
		
		//int int2=Integer.parseInt("a245");  //number format exception
		//System.out.println(int2);
	}

}
