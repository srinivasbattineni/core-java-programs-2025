package com.sriniit.thread.progs;

class MyThread3 implements Runnable {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread-1: ");
            Thread.yield(); // Suggest scheduler to give chance to other threads
        }
    }
}

class MyThread4 implements Runnable {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread-2:");
        }
    }
}
public class YieldExample {
    public static void main(String[] args) {

        Thread t1 = new Thread(new MyThread3());
        System.out.println(t1.getPriority());
        Thread t2 = new Thread(new MyThread4());
        
        System.out.println(t2.getPriority());

        t1.start();
        t2.start();
    }
}


