public class PriorityExample { // تم تغيير اسم الكلاس من Example1 لتجنب التكرار
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> System.out.println("Thread 1 Priority: " +
                Thread.currentThread().getPriority())); //
        Thread t2 = new Thread(() -> System.out.println("Thread 2 Priority: " +
                Thread.currentThread().getPriority())); //

        t1.setPriority(Thread.MIN_PRIORITY); // 1 //
        t2.setPriority(Thread.MAX_PRIORITY); // 10 //

        t1.start(); //
        t2.start(); //
    }
}