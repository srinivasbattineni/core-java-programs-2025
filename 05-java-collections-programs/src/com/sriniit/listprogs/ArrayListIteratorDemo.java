package com.sriniit.listprogs;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListIteratorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> al=new ArrayList<String>();
		
		al.add("Hi");
		al.add("Hello");

		al.add("How are you");
		al.add("Srini");
		
		System.out.println(al);
		
		for(String str:al) {
			System.out.println(str);
		}
		
		System.out.println();
		System.out.println();
		
		Iterator<String> itr=al.iterator();
		
		while(itr.hasNext()) {
			String next=itr.next();
			System.out.println(next);
		}
		

	}

}
