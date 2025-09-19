package com.sriniit.opps.progs;

class Test {

	String str;

	public void add(int a) {
		System.out.println(a);

	}

	public void add(int a, int b) {

		System.out.println(a + b);

	}

	public void add(int a, int b, int c) {
		System.out.println(a + b + c);

	}
}

public class OverloadingDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Test t1 = new Test();
		t1.add(10);
		System.out.println();
		t1.add(10, 20);
		System.out.println();

		t1.add(10, 20, 30);

	}

}
