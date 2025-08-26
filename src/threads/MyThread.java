package threads;

public class MyThread extends Thread {

    @Override
    public void run(){
        System.out.println("Thread is running... " + Thread.currentThread().getName().toUpperCase());
    }

    public static void main(String[] args) {
        MyThread myThread = new MyThread();
        myThread.start();
        myThread.run();

    }

}
