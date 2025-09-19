package com.sriniit.exceptionhandlingprogs;

class InvalidAgeException extends RuntimeException{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 8241683596302900852L;

	public InvalidAgeException(String message) {
		super(message);
		
	}
}

public class CustomExceptionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int age=17;
		
		if(age<18) {
			throw new InvalidAgeException("age must be 18 or above");
		}
		
		else
			System.out.println("eligible for vote");
	}

}
