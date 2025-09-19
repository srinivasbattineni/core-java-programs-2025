package com.sriniit.lambdaprogs;

@FunctionalInterface
interface TestInterface{
	
	public void getInfo();
	
	public static void m1() {
		
		System.out.println("static implementation");
	}
	
public default void m2() {
		
		System.out.println("default implementation");
	}
	
}

public class LambdaDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		TestInterface t= () ->{
			System.out.println("Hi");
			System.out.println("Hello");
		};
			
		
		t.getInfo();
		t.m2();
		TestInterface.m1();
		
		
		

	}

}
