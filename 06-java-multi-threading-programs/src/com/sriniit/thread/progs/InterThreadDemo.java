package com.sriniit.thread.progs;
class SharedResource {
    private int data;
    private boolean available = false;

    public synchronized void produce(int value) {
        while (available) {
            try { wait(); } catch (InterruptedException e) {}
        }
        data = value;
        System.out.println("Produced: " + data);
        available = true;
        System.out.println("notify to consumer");
        notify();  // notify consumer
        
    }

    public synchronized void consume() {
        while (!available) {
            try { wait(); } catch (InterruptedException e) {}
        }
        System.out.println("Consumed: " + data);
        available = false;
        notify();  // notify producer
    }
}

class Producer extends Thread {
    SharedResource resource;

    Producer(SharedResource res) {
        this.resource = res;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            resource.produce(i);
        }
    }
}

class Consumer extends Thread {
    SharedResource resource;

    Consumer(SharedResource res) {
        this.resource = res;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            resource.consume();
        }
    }
}

public class InterThreadDemo {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();
        Producer producer= new Producer(resource);
        producer.start();
        System.out.println("Producer start");
        
        Consumer consumer=new Consumer(resource);
        consumer.start();
    }
}
