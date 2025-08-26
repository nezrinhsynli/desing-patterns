package threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MyThread2 {

    public static void main(String[] args) {
        System.out.println(Runtime.getRuntime().availableProcessors());
        ExecutorService executorService = Executors.newFixedThreadPool(5);
        executorService.submit(() -> System.out.println(Thread.currentThread().getName()));
        executorService.shutdown();
    }

}
