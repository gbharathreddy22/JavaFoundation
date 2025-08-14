package com.dev.stringreferencedatatype;

class Demo{
	
}

//String is a class in java
//reference data type
//variable declared as string
//string is immutable
//2 ways to create the string .. by literals and obj
//String str = "Bharath"; //literals
//String str=new String();
//str2="Bharath";

//String str

public class StringDemo {
	
	public static void main(String[] args) {
		String str=new String();
		str = "Bharath";
		
		System.out.println(str.length());
		
		String str2=new String("Welcome to deloitte");
		
		char charAt=str.charAt(3);
		System.out.println(charAt);
		
		int compareTo = str.compareTo(str2);
		System.out.println(compareTo);
		
		String a = str.concat(str2);
		System.out.println(a);
		
		String substr=str.substring(5);
		System.out.println(substr);
		
		System.out.println(str2.substring(5,11));
		
		String str4 = "                 Deloitte          ";
		System.out.println(str4.strip());//removes empty spaces
		System.out.println(str4.stripLeading());//removes space before the word
		System.out.println(str4.stripTrailing());//removes space after the word
		
		System.out.println(str.toUpperCase());
		System.out.println(str.toLowerCase());
		
		String s = "Deloitte";
		String s1 = "Deloitte";
		
		System.out.println(s==s1);
		System.out.println(s.equals(s1));
		
		System.out.println(s.equalsIgnoreCase(s1));
	}

}
