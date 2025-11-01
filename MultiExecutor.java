import java.util.List;
import java.util.ArrayList;

public class MultiExecutor {
    private final List<Runnable> tasks; //

    public MultiExecutor(List<Runnable> tasks) { //
        this.tasks = tasks;
    }

    public void executeAll() { //
        List<Thread> threads = new ArrayList<>();
        for (Runnable task : tasks) {
            Thread thread = new Thread(task); //
            threads.add(thread);
            thread.start(); //
        }
        System.out.println("All tasks started concurrently.");
        // يمكنك إضافة منطق join هنا إذا كنت تريد الانتظار حتى تنتهي جميع المهام
    }

    public static void main(String[] args) {
        // مثال لاستخدام MultiExecutor
        List<Runnable> tasks = new ArrayList<>();
        tasks.add(() -> System.out.println("Task 1 executed by " + Thread.currentThread().getName()));
        tasks.add(() -> System.out.println("Task 2 executed by " + Thread.currentThread().getName()));
        tasks.add(() -> System.out.println("Task 3 executed by " + Thread.currentThread().getName()));

        MultiExecutor executor = new MultiExecutor(tasks);
        executor.executeAll();
    }
}