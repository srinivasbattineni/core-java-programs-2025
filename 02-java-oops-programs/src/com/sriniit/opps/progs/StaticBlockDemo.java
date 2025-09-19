package com.sriniit.opps.progs;

public class StaticBlockDemo {
	
	static{
		System.out.println("static-block");
	}
	StaticBlockDemo(){
		System.out.println("StaticBlockDemo--constructor");
	}
	
	public static void getInfo() {
		System.out.println("getInfo");
	}
	public void getHello() {
		System.out.println("Hello");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StaticBlockDemo demo=new StaticBlockDemo();
		demo.getHello();
		StaticBlockDemo.getInfo();
		

	}

}
