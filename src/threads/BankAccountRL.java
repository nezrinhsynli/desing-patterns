package threads;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccountRL {

    private int balance = 100;
    private final Lock lock = new ReentrantLock();


    public synchronized void withdraw(int amount) {
        lock.lock();

        if (balance >= amount) {
            System.out.println(Thread.currentThread().getName() + " withdrawing " + amount + " from account");
            balance -= amount;
            System.out.println("Balance: " + balance);
        } else {
            System.out.println(Thread.currentThread().getName() + ": -do not have enough money to withdraw");
        }

        lock.unlock();
    }

    public static void main(String[] args) {
        BankAccountRL account = new BankAccountRL();

        Thread t1 = new Thread(() -> account.withdraw(100), Thread.currentThread().getName());
        Thread t2 = new Thread(() -> account.withdraw(100), Thread.currentThread().getName());

        t1.start();
        t2.start();

    }





}
