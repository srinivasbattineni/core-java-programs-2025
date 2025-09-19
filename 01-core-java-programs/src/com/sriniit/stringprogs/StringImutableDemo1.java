package com.sriniit.stringprogs;

public class StringImutableDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		String s="srini";
//		s=s+"-it";
//		String s1=s+"-solutions";
//		System.out.println(s);
//		System.out.println();
//		System.out.println(s1);
//		
//		System.out.println(s==s1);//false
		
		String str=new String("Srini");
		
		String str1=str.concat("-it-solutions");
		
		System.out.println(str==str1);
		System.out.println(str.equals(str1));

	}

}
