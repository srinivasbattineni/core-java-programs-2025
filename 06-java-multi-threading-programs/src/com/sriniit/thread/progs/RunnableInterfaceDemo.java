package com.sriniit.thread.progs;

public class RunnableInterfaceDemo implements Runnable{
	
	public void run() {
		for(int i=0; i<=5; i++) {
			System.out.println("Main Thread...");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Thread thread = new Thread(new RunnableInterfaceDemo());
		thread.start();


	}

}
