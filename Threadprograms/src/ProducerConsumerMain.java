import java.util.concurrent.*;
import java.util.Scanner;

class Producer extends Thread {
    private BlockingQueue<Integer> queue;
    private int n;
    private int capacity;

    public Producer(BlockingQueue<Integer> queue, int n, int capacity) {
        this.queue = queue;
        this.n = n;
        this.capacity = capacity;
    }

    public void run() {
        try {
            for (int i = 1; i <= n; i++) {
                queue.put(i); // waits if queue is full
                int remaining = capacity - queue.size(); // remaining capacity
                System.out.println("Producer produced - " + i + " | Remaining queue space: " + remaining);
                Thread.sleep(300);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class Consumer extends Thread {
    private BlockingQueue<Integer> queue;
    private int n;
    private int capacity;

    public Consumer(BlockingQueue<Integer> queue, int n, int capacity) {
        this.queue = queue;
        this.n = n;
        this.capacity = capacity;
    }

    public void run() {
        try {
            for (int i = 1; i <= n; i++) {
                int item = queue.take(); // waits if queue is empty
                int remaining = capacity - queue.size();
                System.out.println("Consumer consumed - " + item + " | Remaining queue space: " + remaining);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class ProducerConsumerMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter queue size (buffer capacity) ");
        int capacity = sc.nextInt();

        System.out.print("Enter number of iterations ");
        int n = sc.nextInt();

        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(capacity);

        Producer producer = new Producer(queue, n, capacity);
        Consumer consumer = new Consumer(queue, n, capacity);

        producer.start();
        consumer.start();

        sc.close();
    }
}
