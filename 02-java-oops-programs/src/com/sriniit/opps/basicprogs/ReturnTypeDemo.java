package com.sriniit.opps.basicprogs;

public class ReturnTypeDemo {	
	
	public int addition(int a, int b) {
		int c=a+b;
		return c;
	}	
	public String concatString(String str, String str1) {
		
		String result=str+str1;
		return result;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ReturnTypeDemo demo=new ReturnTypeDemo();		
		System.out.println(demo.addition(10, 20));
		System.out.println(demo.concatString("srini", "-it-solutions"));
	}
}
