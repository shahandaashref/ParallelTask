import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;


class SharedBufferLock {
    private final Queue<String> queue = new LinkedList<>();
    private final int capacity;
    

    private final Lock lock = new ReentrantLock();

    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public SharedBufferLock(int capacity) {
        this.capacity = capacity;
    }

    public void produce(String message) throws InterruptedException {
        lock.lock(); 
        try {

            while (queue.size() == capacity) {
                System.out.println("Buffer is FULL. Producer waiting...");
                notFull.await(); 
            }

            queue.add(message);
            System.out.println("Produced: " + message);


            notEmpty.signalAll();
            
        } finally {
            lock.unlock(); 
        }
    }

    public String consume() throws InterruptedException {
        lock.lock();
        try {

            while (queue.isEmpty()) {
                System.out.println("Buffer is EMPTY. Consumer waiting...");
                notEmpty.await();
            }

            String message = queue.remove();
            System.out.println("Consumed: " + message);


            notFull.signalAll();
            
            return message;
        } finally {
            lock.unlock(); 
        }
    }
}


class ProducerLock implements Runnable {
    private final SharedBufferLock buffer;

    public ProducerLock(SharedBufferLock buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                buffer.produce("Msg " + i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}


class ConsumerLock implements Runnable {
    private final SharedBufferLock buffer;

    public ConsumerLock(SharedBufferLock buffer) {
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


public class ProducerConsumerModern {
    public static void main(String[] args) {
        SharedBufferLock buffer = new SharedBufferLock(2);

        Thread p1 = new Thread(new ProducerLock(buffer));
        Thread c1 = new Thread(new ConsumerLock(buffer));

        p1.start();
        c1.start();
    }
}