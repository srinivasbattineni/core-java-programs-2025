package com.sriniit.exceptionhandlingprogs;

public class FinallyBlockDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i=10;
		try {
			System.out.println(i/0);	
		}	
		catch (Exception e) {
			// TODO: handle exception
		}		
		finally {
			System.out.println("always this block will be executed");
		}
		
		System.out.println("Hello");

	}

}
