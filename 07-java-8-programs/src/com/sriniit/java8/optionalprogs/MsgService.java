package com.sriniit.java8.optionalprogs;
import java.util.Optional;

import java.util.Scanner;


 class User {


	// Without Optional object
	public String getUsernameById(Integer id) {
		if (id == 100) {
			return "Raju";
		} else if (id == 101) {
			return "Rani";
		} else if (id == 102) {
			return "John";
		} else {
			return null;
		}
	}

	// with Optional Object
	public Optional<String> getUsername(Integer id) {
		String name = null;
		if (id == 100) {
			name = "Raju";
		} else if (id == 101) {
			name = "Rani";
		} else if (id == 102) {
			name = "John";
		}
		return Optional.ofNullable(name);
	}
}

public class MsgService {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);

		System.out.println("Enter User ID");
		int userId = s.nextInt();

		User u = new User();
		String userName = u.getUsernameById(userId);
		String msg = userName.toUpperCase() + ", Hello"; 
		System.out.println(msg);
		
		
	/*
	 * Optional<String> username = u.getUsername(userId);
	 * 
	 * if(username.isPresent()) { String name = username.get();
	 * System.out.println(name.toUpperCase()+", Hello"); }else {
	 * System.out.println("No Data Found"); }
	 */
		 
	}
}