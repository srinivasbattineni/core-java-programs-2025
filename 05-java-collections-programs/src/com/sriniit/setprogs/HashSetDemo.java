package com.sriniit.setprogs;

import java.util.HashSet;

public class HashSetDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashSet<Integer> hs=new HashSet<>();
		
		hs.add(null);
		hs.add(20);
		hs.add(30);
		hs.add(20);
		System.out.println(hs);
		hs.add(10);
		hs.add(30);
		hs.add(null);
		
		HashSet<String> set = new HashSet<>();
		set.add("Banana");
		set.add("Apple");
		set.add("Mango");

		System.out.println(set); // Order is unpredictable


	}

}
