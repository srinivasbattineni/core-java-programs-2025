package com.sriniit.exceptionhandlingprogs;


class UserNotFoundException extends RuntimeException{
	
	 UserNotFoundException(String message){
		super(message);
	}
	
}
public class CustomExceptionDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String user="srini";
		
		String user1="Yeswanth"; 
		
		if(user.equals(user1)) {
			System.out.println("User Found");
		}
		else {
			throw new UserNotFoundException(user1+" user not found");
		}

	}

}
