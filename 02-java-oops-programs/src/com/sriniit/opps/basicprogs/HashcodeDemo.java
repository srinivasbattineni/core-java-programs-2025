package com.sriniit.opps.basicprogs;

public class HashcodeDemo {

	public static void main(String[] args) {
		HashcodeDemo u1 = new HashcodeDemo();
		System.out.println(u1.hashCode());

		HashcodeDemo u2 = new HashcodeDemo();
		System.out.println(u2.hashCode());

		HashcodeDemo u3 = new HashcodeDemo();
		System.out.println(u3.hashCode());
	}
}