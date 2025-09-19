package com.sriniit.langpackage;

public class ImmutableDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name = "Hello";
		name.concat(" World"); // This returns a NEW String object
		System.out.println(name); // Still prints "Hello" (original didn't change)

		// To change it, you must assign the new object to a variable
		String newName = name.concat(" World");
		System.out.println(newName); // Prints "Hello World"
		
		
		StringBuilder sbName = new StringBuilder("Hello");
		sbName.append(" World"); // This changes the internal state of the same object
		System.out.println(sbName); // Prints "Hello World" (the original object was changed)

	}

}
