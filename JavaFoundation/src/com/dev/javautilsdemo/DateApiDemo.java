package com.dev.javautilsdemo;

import java.util.Date;

public class DateApiDemo {
	
	public static void main(String[] args) {
		Date now = new Date(); // current date and time
		System.out.println(now);
		
		Date specificDate=new Date(1735296000000L); //Specific date(in milliseconds since
		System.out.println(specificDate);
		
		System.out.println(now.getDay()); //get day of month (deprecated));
		System.out.println(now.getMonth()); //get month (deprecated);+
		
		
		System.out.println(now.after(specificDate));
		System.out.println(now.before(specificDate));
		
	}

}
