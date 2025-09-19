package com.sriniit.opps.basicprogs;

public class InstanceMethodDemo {
	
	public void getInfo() {
		System.out.println("Srini");
		
		InstanceMethodDemo t2=new InstanceMethodDemo();
		t2.getData();
		
		
	}
	
	public void getData() {
		System.out.println("IT-Solution");
		InstanceMethodDemo t3=new InstanceMethodDemo();
		t3.add(20, 30);
	}
	
	public  void add(int a, int b) {
		System.out.println(a+b);
		InstanceMethodDemo t4=new InstanceMethodDemo();
		t4.addString("Hi", " Hello");
	}
	
	public void addString(String str, String str1) {
		
		System.out.println(str+str1);
		
		InstanceMethodDemo t5=new InstanceMethodDemo();
		System.out.println(t5.multiplication(30, 50));
	}
	
	public int multiplication(int a, int b) {

		int c=a*b;
		return c;
	}
	
	public String concatString(String str, String str1) {
		
		String result=str+str1;
		return result;
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		InstanceMethodDemo t= new InstanceMethodDemo();
		
		t.getInfo();  //Srini

	}

}
