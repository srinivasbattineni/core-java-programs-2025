package com.sriniit.thread.progs;
public class SleepExample {

    public static void main(String[] args) {
        System.out.println("Program started...");

        for (int i = 1; i <= 5; i++) {
            System.out.println("Printing: " + i);

            try {
                Thread.sleep(1000); // Sleep for 1 second
            } catch (InterruptedException e) {
                System.out.println("Thread was interrupted: " + e);
            }
        }

        System.out.println("Program ended.");
    }
}
