package com.dev.operators;

public class ConditionalStatements {

	public static void main(String[] args) {
		
		//if, if else, if else ladder , nested if
		
		int a=10;
		int b=20;
		int c=30;
		
		if(a==b) {
			System.out.println("a is equal to b");		
		}
		else {
			System.out.println("a is not equal to b");
		}
		
		//nested if
		if(a==b) {
			System.out.println("a is equal to b");		
		}
		else {
			System.out.println("a is not equal to b");
			if(a>b) {
				System.out.println("a is greater than b");
			}
			else {
				System.out.println("a is not greater than b");
			}
		}
		
		// if else ladder --> with multiple else blocks
		
		//switch case
		/*switch(expression) {
		case 1 : statements;
		break;
		
		default;*/
		}

	}
