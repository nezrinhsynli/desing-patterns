package threads;

public class MyThread1 implements Runnable{

    @Override
    public void run(){
        System.out.println("Thread is running... " + Thread.currentThread().getName().toUpperCase());
    }

    public static void main(String[] args) {
        MyThread1 myThread1 = new MyThread1();
        myThread1.run();
    }



}
