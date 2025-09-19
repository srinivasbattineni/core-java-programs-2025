package com.sriniit.opps.progs;


public class InstanceBlockDemo {
	
	{
		System.out.println("InstanceBlockDemo===");
	}
	InstanceBlockDemo(){
		System.out.println("InstanceBlockDemo-constructor");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		InstanceBlockDemo demo=new InstanceBlockDemo();

	}

}
