//Example: Sum of Numbers using Normal Thread

package com.sriniit.thread.executorFramework;
class SumTask extends Thread {
    private int num;
    private int result;

    public SumTask(int num) {
        this.num = num;
    }

    public void run() {
        int sum = 0;
        for (int i = 1; i <= num; i++) {
            sum += i;
        }
        result = sum;
    }

    public int getResult() {
        return result;
    }
}

public class NormalThreadWithResult {
    public static void main(String[] args) throws InterruptedException {
        SumTask task = new SumTask(10);
        task.start();
        task.join();  // wait for thread to complete

        System.out.println("Result: " + task.getResult());
    }
}

/*
Issues:
Requires join() to wait for thread to finish.

You have to write extra logic to retrieve result.

Not suitable for large-scale concurrent tasks.


*/