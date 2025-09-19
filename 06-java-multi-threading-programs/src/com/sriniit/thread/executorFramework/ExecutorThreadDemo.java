package com.sriniit.thread.executorFramework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class MyRunnableTask implements Runnable {
	private String taskName;

	public MyRunnableTask(String name) {
		this.taskName = name;
	}

	public void run() {
		System.out.println(taskName + " is running by " + Thread.currentThread().getName());
	}
}

public class ExecutorThreadDemo {
	public static void main(String[] args) {
		ExecutorService executor = Executors.newFixedThreadPool(2);

		executor.execute(new MyRunnableTask("Task 1"));
		executor.execute(new MyRunnableTask("Task 2"));
		executor.execute(new MyRunnableTask("Task 3"));
		executor.execute(new MyRunnableTask("Task 4"));

		executor.shutdown(); // Important to release resources
	}
}

//Advantages:
//Reuses a pool of threads (newFixedThreadPool(2)).
//Efficient for many tasks.
//Framework handles thread lifecycle.
//Cleaner and more maintainable code.
