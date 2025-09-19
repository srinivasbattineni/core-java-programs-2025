package com.sriniit.stringprogs;

public class StringBufferDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		StringBuffer str=new StringBuffer("Srini-");
		
		str.append("it");
		StringBuffer str1=str.append("-solutions");
		
		System.out.println(str);
		
		//System.out.println(str1);
		
		System.out.println(str==str1);

	}

}
