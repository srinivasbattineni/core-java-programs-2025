package com.sriniit.opps.basicprogs;

public class StaticMethodDemo {
	
	public static void getInfo() {
		System.out.println("static method implementation");		
	}
	
	public static void add(int a, int b) {
		
		System.out.println(a+b);
	}
	
	public static void concatStrings(String str, String str1) {
		System.out.println(str+str1);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StaticMethodDemo.getInfo();
		StaticMethodDemo.add(20, 30);
		StaticMethodDemo.concatStrings("Hi", " Hello");

	}

}
