package com.amricetti.loom;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VirtualThreadExecutorService {

    public long runTasksWithVirtualThreads(int numberOfTasks, int sleepMillisPerTask) {
        long startTime = System.currentTimeMillis();

        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < numberOfTasks; i++) {
                final int taskId = i;
                executor.submit(() -> {
                    try {
                        Thread.sleep(sleepMillisPerTask);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    return taskId;
                });
            }
        } // Auto-closes and waits for all virtual threads to complete

        return System.currentTimeMillis() - startTime;
    }
}
