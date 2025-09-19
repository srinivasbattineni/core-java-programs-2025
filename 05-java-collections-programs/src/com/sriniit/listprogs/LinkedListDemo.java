package com.sriniit.listprogs;

import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedList ll=new LinkedList();
		ll.add("hello");
		ll.add(40);
		ll.add(null);
		ll.add(10.205);
		ll.add(20f);
		System.out.println(ll);
		ll.addFirst("srini");
		System.out.println(ll);

	}

}
