//Executor Framework with Callable + Future

//Example: Sum of Numbers using Executor Framework

package com.sriniit.thread.executorFramework;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class SumCallable implements Callable<Integer> {
    private int num;

    public SumCallable(int num) {
        this.num = num;
    }

    public Integer call()   {
        int sum = 0;
        for (int i = 1; i <= num; i++) {
            sum += i;
        }
        return sum;
    }
}

public class ExecutorCallableWithResult {
    public static void main(String[] args) throws InterruptedException, ExecutionException  {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        Future<Integer> future = executor.submit(new SumCallable(10));

        // You can do other work here if needed

        int result = future.get();  // blocks until result is ready
        System.out.println("Result: " + result);

        executor.shutdown();
    }
}
/*
 * 
 * Use Executor + Callable + Future when:

You need to return a result from a background task.

You want better thread reuse and management.

You need scalability and maintainability.

*/
