package com.sriniit.exceptionhandlingprogs;

public class ThrowDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int age=17;
		
		if(age<18) {
			throw new ArithmeticException("age must be 18 or above");
		}
		
		else
			System.out.println("eligible for vote");

	}

}
