package threads;

import java.util.LinkedList;
import java.util.Queue;

public class OrderQueue {

    private final Queue<String> orders = new LinkedList<>();
    private final int LIMIT = 5;

    public synchronized void produce(String order) throws InterruptedException {
        while (LIMIT == order.length()) {
            System.out.println("Ambar doludur. Yeni sifaris gozleyir...");
            wait();
        }
        orders.add(order);
        System.out.println("Sifaris elave olundu: " + order);
        notifyAll();
    }

    public synchronized void consume() throws InterruptedException {

        while (orders.isEmpty()) {
            System.out.println("Sifaris yoxdur. Isci gozleyir...");
            wait();
        }
        String order = orders.poll();
        System.out.println("Sifaris emal edildi: " + order);
        notifyAll();
    }

}

class ECommerceSystem {
    public static void main(String[] args) {
        OrderQueue orderQueue = new OrderQueue();

        var producer = new Thread(() -> {
            int orderId = 1;
            try {
                while (true) {
                    orderQueue.produce("Order-" + orderId++);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        var consume = new Thread(() -> {
            try {
                while (true) {
                    orderQueue.consume();
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        producer.start();
        consume.start();
    }
}

