package com.dev.operators;

public class ShiftOperators {
	
	public static void main(String[] args)
	{
		// left shift, right shift, signed right shift, signed left shift, unsigned right shit
		
		int a=10; //1010
		System.out.println(a<<2); //101000 //left shift  //binary bits will be moved to left 2 bits 
		
		System.out.println(a>>2); //0010 //right shift //binary bits will be moved to right 2 bits
		
		int b= -10;
		System.out.println(b>>>2);
		
	}
}
