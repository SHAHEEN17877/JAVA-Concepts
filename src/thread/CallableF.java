package thread;
//Callable and Future

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class MyCallable implements Callable<Integer> {
    private final int num;

    public MyCallable(int num) {
        this.num = num;
    }

    @Override
    public Integer call() throws Exception {
        System.out.println(Thread.currentThread().getName() + " is calculating square of " + num);
        Thread.sleep(2000); // simulate delay
        return num * num;   // return result
    }
}

public class CallableF {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Submitting Callable tasks
        Future<Integer> future1 = executor.submit(new MyCallable(5));
        Future<Integer> future2 = executor.submit(new MyCallable(10));
        Future<Integer> future3 = executor.submit(new MyCallable(15));

        // Getting results from Future
        System.out.println("Square of 5: " + future1.get());
        System.out.println("Square of 10: " + future2.get());
        System.out.println("Square of 15: " + future3.get());

        executor.shutdown();
    }
}


//ou already know Runnable just runs a task and doesn’t return any result.
//But sometimes we need a task to return a value or throw an exception.
//That’s where Callable and Future come in.
//
//🔹 Callable
//
//Similar to Runnable but can return a result.
//
//Its call() method can throw checked exceptions.
//
//Defined as:
//
//public interface Callable<V> {
//    V call() throws Exception;
//}
//
//🔹 Future
//
//Represents the result of an asynchronous computation.
//
//Returned when you submit a Callable to an ExecutorService.
//
//You can use:
//
//get() → waits for result and returns it
//
//isDone() → checks if task is finished
//
//cancel(true/false) → cancels task execution
