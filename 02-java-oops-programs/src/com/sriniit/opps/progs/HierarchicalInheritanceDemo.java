package com.sriniit.opps.progs;

class A{
	public void money() {
		System.out.println("parent-Money");
	}
}

class B extends A
{
}

class C extends A{
	
}
public class HierarchicalInheritanceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		B b1=new B();
		b1.money();
		System.out.println();
		
		C c1= new C();
		c1.money();

	}

}
