package com.sriniit.opps.progs;

 class Student11 {

	int id;
	String name;
	
}
 
 public class HashCodeDemo{



	public static void main(String[] args) {

		Student11 s = new Student11();
		s.id = 101;
		s.name = "John";

		System.out.println(s); // toString ( ) will be called
		System.out.println(s.hashCode());
	}

	

}
