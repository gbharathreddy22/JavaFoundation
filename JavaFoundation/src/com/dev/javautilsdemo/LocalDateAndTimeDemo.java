package com.dev.javautilsdemo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LocalDateAndTimeDemo {

	public static void main(String[] args) {
		LocalDateTime now= LocalDateTime.now();
		System.out.println(now); //prints current data and time in normal format
		
		LocalDateTime of = LocalDateTime.of(2023, 10,1,12,32,40);
		System.out.println(of);
		
		now.plusDays(5); //adds 5days to current date and time
		System.out.println(now);
		
		LocalDateTime plusWeeks = now.plusWeeks(2);
		System.out.println(plusWeeks);
		
		DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm::ss");
		String format=now.format(formatter);
		System.out.println(format);
		
		boolean after = now.isAfter(of);
		System.out.println(after);
		
		boolean before=now.isBefore(of);
		System.out.println(before);
		
	}

}
