package com.sriniit.opps.progs;

class Person{
	
	int id;
	String name;
	
	Person(int id, String name){
		this.id=id;
		this.name=name;				
	}
	
	public String toString() {
		return "id==="+id+"   "+"name==="+name;
	}
}

public class ToStringDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Person p1= new Person(101, "Srini");
		System.out.println(p1);

	}

}
