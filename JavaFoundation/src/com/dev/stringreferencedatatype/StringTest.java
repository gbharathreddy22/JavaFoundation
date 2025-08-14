package com.dev.stringreferencedatatype;

public class StringTest {
	
	public static void main(String[] args) {
		String str="Welcome to Deloitte 2025 !!!";
		
		String s2= str.toUpperCase();
		
		if(str==s2) {
			System.out.println("Yes the string is in uppercase");
			
		}
		else {
			System.out.println("No the string is not in uppercase");

		}
		
		System.out.println(str.toCharArray());
		int uc = 0;
		int lc=0;
		int dc=0;
		int sc=0;
		int sp=0;
		
		for (char ch : str.toCharArray()) {
			if(Character.isUpperCase(ch)) {
				uc++;
			}
			else if(Character.isLowerCase(ch)) {
				lc++;
			}
			else if(Character.isDigit(ch)) {
				dc++;
			}
			else if(Character.isWhitespace(ch)) {
				sc++;
			}
			else {
				sp++;
			}
			
		}
		
		System.out.println(uc);
		System.out.println(lc);
		System.out.println(dc);
		System.out.println(sc);
		System.out.println(sp);
		
		
	}

}
