package com.dev.javautilsdemo;

import java.util.Calendar;

public class CalendarDemo {

	public static void main(String[] args) {
		Calendar cal =Calendar.getInstance();  //object cannot be created so we should not use new
		System.out.println(cal.getTime());
		
		cal.set(Calendar.YEAR, 2023);
		cal.set(Calendar.MONTH, Calendar.SEPTEMBER);
		cal.set(Calendar.DAY_OF_MONTH, 06);
		
		System.out.println(cal.getTime()); //after modified

		
		System.out.println(cal.get(Calendar.YEAR)); //get year
		System.out.println(cal.get(Calendar.MONTH)); //get month
		System.out.println(cal.get(Calendar.DAY_OF_MONTH)); //get day of month

		
		
		cal.add(Calendar.YEAR,1); //get year incremented by 1
		System.out.println(cal.getTime());
		cal.add(Calendar.MONTH, 1); //add 1 month to the current month
		System.out.println(cal.getTime());
		cal.add(Calendar.DAY_OF_MONTH, 7); //add 7 days to the current date
		System.out.println(cal.getTime());

	}

}
