package threads;

import org.w3c.dom.css.Counter;

import java.util.concurrent.atomic.AtomicInteger;

public class TestThread {

    public static void main(String[] args) throws InterruptedException {
        final Counter counter = new Counter();

        for (int i = 0; i < 1000; i++) {

            new Thread(new Runnable() {
                @Override
                public void run() {
                    counter.increment();
                }
            });

        }
        Thread.sleep(6000);
        System.out.println("Final number (should be 1000): " + counter.value());
    }

    static class Counter {
        private AtomicInteger atomicInteger = new AtomicInteger(0);

        public void increment() {
            atomicInteger.getAndIncrement();
        }

        public int value() {
            return atomicInteger.get();
        }
    }


}


