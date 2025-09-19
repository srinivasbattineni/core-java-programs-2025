package com.sriniit.opps.progs;

class Parent {

	public void parentInfo() {
		System.out.println("Parent-implentation");
	}
}

class Child extends Parent {

	public void childInfo() {
		System.out.println("Child-implentation");
	}

}

public class InheritanceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Parent p=new Parent();
		p.parentInfo();
		

		Child ch = new Child();
		ch.childInfo();
		ch.parentInfo();
	}

}
