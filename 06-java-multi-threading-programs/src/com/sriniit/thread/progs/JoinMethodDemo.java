package com.sriniit.thread.progs;

class MyThread extends Thread {
    MyThread(String name) {
        super(name);
    }

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(getName() + ": " + i);
            try {
                Thread.sleep(500); // Simulate some task
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class JoinMethodDemo {

    public static void main(String[] args) {
        Thread t1 = new MyThread("Thread-1");
        Thread t2 = new MyThread("Thread-2");

        t1.start(); // Start first thread
        try {
            t1.join(); // Wait until t1 finishes
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        t2.start(); // Start second thread only after t1 completes
    }
}



