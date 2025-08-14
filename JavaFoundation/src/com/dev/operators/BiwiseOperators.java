package com.dev.operators;

public class BiwiseOperators {

	public static void main(String[] args) {
		
		// &, | , ^ , ~
		//returns integer as a result
		
		int a=10;  //for 10 bitwise is 1010
		int b=15;  // 15 = 1111
		
		System.out.println(a&b); // binary and
		System.out.println(a|b); // binary OR
		System.out.println(a^b); // XOR
		System.out.println(~b); //compliment ==> 2's compliment
	
	}
}
