package com.dev.javautilsdemo;

import java.time.LocalDate;
import java.time.LocalTime;

public class LocalDateDemo {

	public static void main(String[] args) {
		LocalDate today = LocalDate.now();
		System.out.println(today);
		
		System.out.println(today.getYear());
		System.out.println(today.getMonthValue());
		System.out.println(today.getDayOfMonth());
		
		System.out.println(today.plusWeeks(2));
		
		LocalDate of = LocalDate.of(1990, 6, 1);
		System.out.println(of);
		
		
		LocalTime time=LocalTime.now();
		System.out.println(time);
		
		System.out.println(time.getHour());
		System.out.println(time.getMinute());
		System.out.println(time.getSecond());
		
		LocalTime noon = LocalTime.of(12, 0);
		System.out.println(noon);
		
		LocalTime Lunch = LocalTime.of(13, 30);
		System.out.println(Lunch);
		
		System.out.println(time.plusHours(3));
		System.out.println(time.minusHours(2));

	}

}
