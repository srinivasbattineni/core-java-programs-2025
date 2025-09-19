package com.sriniit.opps.basicprogs;
import java.util.Arrays;

public class ArrayMethodsDemo {

	public static void main(String[] args) {
		
		//object creation
		ArrayMethodsDemo m = new ArrayMethodsDemo();

		int[] ar = { 1, 2, 3 };
		m.print(ar);
		
		m.fullname("srini", "-it");
	}

	void fullname(String fname, String lname) {
		String name = fname + lname;
		System.out.println(name);
	}

	void print(int[] arr) {
		System.out.println(Arrays.toString(arr));
	}
}