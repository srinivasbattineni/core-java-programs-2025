package com.sriniit.thread.progs;
class MyThread1 implements Runnable {
    public void run() {
        System.out.println("Thread-1 started");
        try {
            Thread.sleep(10); // Simulating some work
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Thread-1 finished");
    }
}

class MyThread2 implements Runnable {
    public void run() {
        System.out.println("Thread-2 started");
        try {
            Thread.sleep(10); // Simulating some work
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Thread-2 finished");
    }
}

public class JoinExample {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MyThread1());
        Thread t2 = new Thread(new MyThread2());

        t1.start();
        t2.start();

        try {
            // Main thread waits for both t1 and t2 to complete
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Main thread finished after t1 and t2");
    }
}
