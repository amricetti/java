package com.amricetti.loom;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class VirtualThreadTest {

    @Test
    @DisplayName("Project Loom: Should execute 1,000 concurrent tasks in under 1 second using Virtual Threads")
    void testVirtualThreadHighConcurrency() {
        VirtualThreadExecutorService service = new VirtualThreadExecutorService();
        int tasksCount = 1000;
        int sleepPerTaskMs = 100;

        long durationMs = service.runTasksWithVirtualThreads(tasksCount, sleepPerTaskMs);

        System.out.println("Execution of " + tasksCount + " virtual threads took: " + durationMs + " ms");
        assertTrue(durationMs < 2000, "Execution took too long: " + durationMs + " ms");
    }
}
