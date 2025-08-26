package threads;

public class Resource {
    private final String name;

    public Resource(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

}

class DeadLock {
    public static void main(String[] args) {
        Resource r1 = new Resource("R1");
        Resource r2 = new Resource("R2");

        Thread t1 = new Thread(() -> {

            synchronized (r1) {
                System.out.println(Thread.currentThread().getName() + " Thread 1");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ignored) {
                    //ig
                }
            }

        });
    }
}

