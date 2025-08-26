package threads;

public class BankAccount {

    private int balance = 100;

    public synchronized void withdraw(int amount) {

        synchronized (this) {
            if (balance >= amount) {
                System.out.println(Thread.currentThread().getName() + " withdrawing " + amount + " from account");
                balance -= amount;
                System.out.println("Balance: " + balance);
            } else {
                System.out.println(Thread.currentThread().getName() + ": -do not have enough money to withdraw");
            }
        }

    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        Thread t1 = new Thread(() -> account.withdraw(100), Thread.currentThread().getName());
        Thread t2 = new Thread(() -> account.withdraw(100), Thread.currentThread().getName());

        t1.start();
        t2.start();

    }

}
