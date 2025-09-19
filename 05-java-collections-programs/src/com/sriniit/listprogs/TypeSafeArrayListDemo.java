package com.sriniit.listprogs;

import java.util.ArrayList;

class Student{
	private int id;
	private String name;
	private double grade;
	Student(int id, String name, double grade){
		this.id=id;
		this.name=name;
		this.grade=grade;
	}
	
//	public void display() {
//		System.out.println(id+"  "+name+" "+grade);
//	}
//	public String getStudentInfo() {
//		return id+" "+name+" "+grade;
//	}
//	
}

public class TypeSafeArrayListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Student> stdentList=new ArrayList<>();
		
		stdentList.add(new Student(101, "Srini", 90.5));
		stdentList.add(new Student(102, "Anu", 91.5));
		stdentList.add(new Student(103, "Yojith", 92.5));
		stdentList.add(new Student(104, "Yeswanth", 93.5));
		
		System.out.println("student list");
		
		for(Student s:stdentList) {
		//	s.getStudentInfo();
			System.out.println(s);
		}
		
		

	}

}
