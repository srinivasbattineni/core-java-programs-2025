package com.sriniit.thread.progs;
class BankAccount2 {
    private int balance = 100;

    public   void  deposit(int amount) {
        int newBalance = balance + amount;
        
        System.out.println(newBalance);

        // Simulate delay to allow thread switch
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

class DepositTask extends Thread {
    private BankAccount2 account;

    public DepositTask(BankAccount2 account) {
        this.account = account;
    }

    public void run() {
        for (int i = 0; i < 10; i++) {
            account.deposit(1);
        }
    }
}

public class NoSyncExample {
    public static void main(String[] args) throws InterruptedException {
        BankAccount2 account = new BankAccount2();

        DepositTask t1 = new DepositTask(account);
        DepositTask t2 = new DepositTask(account);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Balance: ₹" + account.getBalance());
    }
}
