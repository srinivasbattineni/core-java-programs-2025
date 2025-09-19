package com.sriniit.thread.progs;

public class ThreadClassDemo extends Thread{
	
	public void run() {
		for(int i=0; i<=5; i++) {
			System.out.println("Child Thread...");
		}
	}

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ThreadClassDemo t=new ThreadClassDemo();
		t.start();
		
		for(int i=0; i<=5; i++) {
			System.out.println("Main Thread...");
			//Thread.sleep(10);
		}
		

	}

}
