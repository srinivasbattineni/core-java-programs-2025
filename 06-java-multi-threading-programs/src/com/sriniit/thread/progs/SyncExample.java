package com.sriniit.thread.progs;
class BankAccount3 {
    private int balance = 100;

    public synchronized void deposit(int amount) {
        int newBalance = balance + amount;

        // Simulate delay
	        try {
	            Thread.sleep(1);
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }

        balance = newBalance;
    }

    public int getBalance() {
        return balance;
    }
}

class DepositTask1 extends Thread {
    private BankAccount3 account;

    public DepositTask1(BankAccount3 account) {
        this.account = account;
    }

    public void run() {
        for (int i = 0; i < 10; i++) {
            account.deposit(1);
        }
    }
}

public class SyncExample {
    public static void main(String[] args) throws InterruptedException {
        BankAccount3 account = new BankAccount3();

        DepositTask1 t1 = new DepositTask1(account);
        DepositTask1 t2 = new DepositTask1(account);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Balance: ₹" + account.getBalance());
    }
}
