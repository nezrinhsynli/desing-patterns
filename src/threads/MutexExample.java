package threads;

import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

public class MutexExample {

    private static int counter = 0;
    private static final ReentrantLock reentrantLock = new ReentrantLock();

    public static void main(String[] args) {
        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                reentrantLock.lock();
            }
            try {
                counter++;
            } finally {
                reentrantLock.unlock();
            }
        };


        var t1 = new Thread(task);
        var t2 = new Thread(task);
        t1.start();
        t2.start();
    }

    public static int getCounter() {
        return counter;
    }

    public static void setCounter(int counter) {
        MutexExample.counter = counter;
    }
}


class SemaphoreExample {

    private static final Semaphore semaphore = new Semaphore(2);

    public static void main(String[] args) {
        Runnable task = () -> {
            try {
                semaphore.acquire();
                System.out.println(Thread.currentThread().getName() + "resursa daxil oldu");
                Thread.sleep(1000);
                System.out.println(Thread.currentThread().getName() + "cixir");
            } catch (InterruptedException ignored) {

            } finally {
                semaphore.release();

            }
        };

        for (int i = 0; i < 5; i++) {
            new Thread(task).start();
        }

    }
}
