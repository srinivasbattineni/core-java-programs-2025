package com.sriniit.opps.progs;

class Parent2 {

	public void money(int a, int b) {

		System.out.println(a + b);

	}

}

class Child2 extends Parent2 {

	public void money(int a, int b) {

		System.out.println(a * b);

	}

}

public class OverridingDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Parent2 p2=new Parent2();
		p2.money(10, 20);
		
		System.out.println();
		
		Child2 ch2=new Child2();
		
		ch2.money(10, 20);

	}

}
