package com.sriniit.functionlinterfaceprogs;

import java.util.function.Predicate;

public class PredicateDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String [] names= {"Srini", "Ashok", "Bharath", "Haritha","Priya", "Yashoda","Sasi"};
		
		Predicate<String> p=name->name.charAt(0)=='H';
		
		for(String name:names) {
			if(p.test(name)) {
				System.out.println(name);
			}
		}

	}

}
