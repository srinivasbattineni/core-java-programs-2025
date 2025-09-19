package com.sriniit.opps.progs;

public class ClonableDemo implements Cloneable{

	public static void main(String[] args) throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		
		ClonableDemo demo=new ClonableDemo();
		
		System.out.println(demo);
		
		Object clone=demo.clone();
		
		System.out.println(clone);
		

	}

}
