import java.util.LinkedList;
import java.util.Queue;


class SharedBuffer {
    private final Queue<String> queue = new LinkedList<>();
    private final int capacity;

    public SharedBuffer(int capacity) {
        this.capacity = capacity;
    }


    public synchronized void produce(String message) throws InterruptedException {

        while (queue.size() == capacity) {
            System.out.println("Buffer is FULL. Producer is waiting...");
            wait();
        }


        queue.add(message);
        System.out.println("Produced: " + message);


        notifyAll();
    }


    public synchronized String consume() throws InterruptedException {

        while (queue.isEmpty()) {
            System.out.println("Buffer is EMPTY. Consumer is waiting...");
            wait(); 
        }


        String message = queue.remove();
        System.out.println("Consumed: " + message);


        notifyAll();
        return message;
    }
}


class Producer implements Runnable {
    private final SharedBuffer buffer;

    public Producer(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                buffer.produce("Message " + i);
                Thread.sleep(500); 
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}


class Consumer implements Runnable {
    private final SharedBuffer buffer;

    public Consumer(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                buffer.consume();
                Thread.sleep(1000); 
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}


public class ProducerConsumerLegacy {
    public static void main(String[] args) {
        SharedBuffer buffer = new SharedBuffer(3); 

        Thread t1 = new Thread(new Producer(buffer), "Producer");
        Thread t2 = new Thread(new Consumer(buffer), "Consumer");

        t1.start();
        t2.start();
    }
}