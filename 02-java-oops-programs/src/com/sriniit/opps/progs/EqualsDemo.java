package com.sriniit.opps.progs;

class Student{
	
	int studentId;
	String studentName;
	
	Student(int studentId,String studentName){
		
		this.studentId=studentId;
		this.studentName=studentName;
		
	}
}
public class EqualsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student s1=new Student(101, "ashok");
		Student s2=new Student(101, "ashok");
		
		System.out.println(s1.equals(s2));
		
		String str=new String("hi");
		String str1=new String("hi");
		
		System.out.println(str.equals(str1));

	}

}
