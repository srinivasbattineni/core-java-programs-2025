package com.sriniit.listprogs;

import java.util.ArrayList;

public class ArrayListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList al =new ArrayList();
		
		al.add(10);
		al.add("Srini");
		al.add(10.5);
		al.add(true);		
		System.out.println(al);
		al.remove(3);
		System.out.println(al);
		al.add(false);
		System.out.println(al);

	}

}
