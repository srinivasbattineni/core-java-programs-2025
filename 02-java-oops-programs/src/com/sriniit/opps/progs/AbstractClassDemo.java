package com.sriniit.opps.progs;

abstract class  AbstractParent{
	
	AbstractParent(){
		System.out.println("AbstractParent constructor");
	}
	
	public abstract void parentDemo();
	
	public abstract void getInfo();
	
	public void hello() {
		System.out.println("Hello");
	}

	
}

class ChildDemo extends AbstractParent{

	@Override
	public void parentDemo() {
		// TODO Auto-generated method stub
		
		System.out.println("ChildDemo");
		
	}

	@Override
	public void getInfo() {
		// TODO Auto-generated method stub
		System.out.println("getInfo....");
		
	}
	
	
}

public class AbstractClassDemo {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChildDemo demo=new ChildDemo();
		
		
		

	}

}
