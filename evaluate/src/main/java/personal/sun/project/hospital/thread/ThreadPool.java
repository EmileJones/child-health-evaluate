package personal.sun.project.hospital.thread;

import java.util.concurrent.*;

public class ThreadPool {
    private static final ExecutorService executor = Executors.newFixedThreadPool(8);

    public static void submit(Runnable mission) {
        executor.submit(mission);
    }

    public static <T> Future<T> submit(Callable<T> mission) {
        FutureTask<T> booleanFutureTask = new FutureTask<>(mission);
        executor.submit(booleanFutureTask);
        return booleanFutureTask;
    }
}
