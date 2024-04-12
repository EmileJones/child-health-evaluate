package personal.sun.project.hospital.thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPool {
    private static final ExecutorService executor = Executors.newFixedThreadPool(3);

    public static void submit(Runnable mission){
        executor.submit(mission);
    }
}
