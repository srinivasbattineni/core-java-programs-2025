package com.sriniit.setprogs;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedHashSet<String> hs=new LinkedHashSet<>();		
		hs.add("Banana");
		hs.add("Apple");
		hs.add("Mango");	
		hs.add("Mango");
		hs.add(null);
		System.out.println(hs);			

	}

}
