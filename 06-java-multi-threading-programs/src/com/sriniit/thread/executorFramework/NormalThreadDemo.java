package com.sriniit.thread.executorFramework;
class MyTask extends Thread {
    private String taskName;

    public MyTask(String name) {
        this.taskName = name;
    }

    public void run() {
        System.out.println(taskName + " is running by " + Thread.currentThread().getName());
    }
}

public class NormalThreadDemo {
    public static void main(String[] args) {
        MyTask t1 = new MyTask("Task 1");
        MyTask t2 = new MyTask("Task 2");
        MyTask t3 = new MyTask("Task 3");

        t1.start();
        t2.start();
        t3.start();
    }
}


// Disadvantages:
//For every task, a new thread is created.
//No thread reuse.
//Manual thread management.
//Can exhaust system resources if many threads are created.
