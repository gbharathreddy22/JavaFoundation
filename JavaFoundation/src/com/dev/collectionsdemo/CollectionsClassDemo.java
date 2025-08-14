package com.dev.collectionsdemo;

import java.util.ArrayList;
import java.util.Collections;

public class CollectionsClassDemo {

	public static void main(String[] args) {
		ArrayList<Integer> alInt = new ArrayList<>();
		alInt.add(12);
		alInt.add(122);
		alInt.add(123);
		alInt.add(1224);
		alInt.add(125);
		alInt.add(102);
		alInt.add(162);
		alInt.add(182);
		alInt.add(127);
		alInt.add(112);
		
		System.out.println(alInt);
		Collections.sort(alInt);
		System.out.println(alInt);
		
		Collections.reverse(alInt);
		System.out.println(alInt);
		
		Collections.shuffle(alInt);
		System.out.println(alInt);
		
		System.out.println(Collections.max(alInt));
		System.out.println(Collections.min(alInt));
		
		
	}

}
