package com.sriniit.stringprogs;

public class StringBuilderDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StringBuilder str=new StringBuilder("Srini-");
		
		str.append("it-");
		
		StringBuilder str1=str.append("solutions");
		
		System.out.println(str);
		
		System.out.println(str==str1);

	}

}
