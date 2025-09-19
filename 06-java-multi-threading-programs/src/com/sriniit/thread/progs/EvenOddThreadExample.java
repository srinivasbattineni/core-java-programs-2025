package com.sriniit.thread.progs;
class NumberPrinter {
    private int number = 1;
    private final int MAX = 10;

    public synchronized void printOdd() {
        while (number <= MAX) {
            if (number % 2 == 0) {
                try {
                    wait(); // wait for even thread to complete
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("Odd  Thread: " + number);
                number++;
                notify(); // notify even thread
            }
        }
    }

    public synchronized void printEven() {
        while (number <= MAX) {
            if (number % 2 == 1) {
                try {
                    wait(); // wait for odd thread to complete
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("Even Thread: " + number);
                number++;
                notify(); // notify odd thread
            }
        }
    }
}

public class EvenOddThreadExample {
    public static void main(String[] args) {
        final NumberPrinter printer = new NumberPrinter();

        Thread oddThread = new Thread(new Runnable() {
            public void run() {
            	System.out.println("before Odd");
                printer.printOdd();
                System.out.println("After Odd");
            }
        });

        Thread evenThread = new Thread(new Runnable() {
            public void run() {
            	System.out.println("before even");
                printer.printEven();
                System.out.println("after even");
            }
        });

        System.out.println("step-1--oddThread.start();");
        oddThread.start();
        System.out.println("step2---evenThread.start();");
        evenThread.start();
    }
}
