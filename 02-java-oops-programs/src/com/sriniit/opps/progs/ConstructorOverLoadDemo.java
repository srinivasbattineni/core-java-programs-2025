package com.sriniit.opps.progs;

public class ConstructorOverLoadDemo {
	
	ConstructorOverLoadDemo()
	{
		System.out.println("default- constructor");
	}
	
	ConstructorOverLoadDemo(float f)
	{
		System.out.println("singel parameter- constructor "+f);
	}
	ConstructorOverLoadDemo(int a, int b)
	{
		System.out.println("two parameters constructor "+(a+b));
	}
	ConstructorOverLoadDemo(String str,String str1,String str2)
	{
		System.out.println("three parameters constructor  "+ str+str1+str2);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ConstructorOverLoadDemo demo=new ConstructorOverLoadDemo();
		
		ConstructorOverLoadDemo demo1=new ConstructorOverLoadDemo(10.0f);
		
		ConstructorOverLoadDemo demo2=new ConstructorOverLoadDemo(10,20);
		
		ConstructorOverLoadDemo demo3=new ConstructorOverLoadDemo("hi ", " hello"," how are you..!");		

	}

}
