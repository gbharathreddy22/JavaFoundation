package com.dev.javautilsdemo;

import java.util.StringTokenizer;


public class StringTokenizerDemo {

	public static void main(String[] args) {
		String str = "Welcome to Deloitte";
		
		StringTokenizer tokens = new StringTokenizer(str);
		System.out.println("Total no.of tokens are : "+tokens.countTokens());
		while(tokens.hasMoreTokens()) {
			System.out.println(tokens.nextToken());
			
		}
		
		System.out.println("*******");
		StringTokenizer tokens1 = new StringTokenizer(str,"e");
		System.out.println("Total no.of tokens are : "+tokens1.countTokens());
		while(tokens1.hasMoreTokens()) {
			System.out.println(tokens1.nextToken());	
		}
		
		System.out.println("*******");
		StringTokenizer tokens2 = new StringTokenizer(str,"e",true);
		System.out.println("Total no.of tokens are : "+tokens2.countTokens());
		while(tokens2.hasMoreTokens()) {
			System.out.println(tokens2.nextToken());	
		}
		
		
 }

}
