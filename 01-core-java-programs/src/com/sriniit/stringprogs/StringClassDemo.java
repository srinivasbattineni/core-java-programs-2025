package com.sriniit.stringprogs;

public class StringClassDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
String str1="Srini";
		
		String str2="Srini";    // in SCP object will be created
		
		System.out.println(System.identityHashCode(str1));
		System.out.println(System.identityHashCode(str2));
		System.out.println(str1==str2);		
		
		
		String str3= new String("Srini-it");  // in Heap memory object will be created		
		System.out.println(System.identityHashCode(str3));
		
		String str4= new String("Srini-it");		
		System.out.println(System.identityHashCode(str4));		
		
		System.out.println(str3==str4);  // false		
		
		System.out.println(str3.equals(str4));  // true

	}

}
