	package com.sriniit.thread.progs;
public class ThreadLifeCycleDemo implements Runnable {

	public void run() {
		System.out.println("run () method started...");

		try {
			Thread.sleep(5000); // blocked state
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		System.out.println("run () method ended...");
	}

	public static void main(String... args) {
		ThreadLifeCycleDemo d = new ThreadLifeCycleDemo();

		Thread t = new Thread(d); // new state
		t.start(); // runnable state
	}
}