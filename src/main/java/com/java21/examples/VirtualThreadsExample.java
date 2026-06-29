package com.java21.examples;

import java.util.concurrent.Executors;

public class VirtualThreadsExample {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Virtual Threads Examples ===\n");

        // Example 1: Simple Virtual Thread
        example1SimpleVirtualThread();

        // Example 2: Multiple Virtual Threads
        example2MultipleVirtualThreads();

        // Example 3: Virtual Thread Executor
        example3VirtualThreadExecutor();

        // Example 4: Compare Thread Performance
        example4ComparePerformance();

        System.out.println("\n=== All examples completed ===");
    }

    // Example 1: Create and run a single virtual thread
    public static void example1SimpleVirtualThread() throws InterruptedException {
        System.out.println("Example 1: Simple Virtual Thread");

        Thread vThread = Thread.ofVirtual()
                .name("virtual-thread-1")
                .start(() -> {
                    System.out.println("Running in: " + Thread.currentThread().getName());
                });

        vThread.join();
        System.out.println();
    }

    // Example 2: Create multiple virtual threads
    public static void example2MultipleVirtualThreads() throws InterruptedException {
        System.out.println("Example 2: Multiple Virtual Threads");

        Thread[] threads = new Thread[5];
        for (int i = 0; i < 5; i++) {
            final int taskId = i;
            threads[i] = Thread.ofVirtual()
                    .name("vt-" + i)
                    .start(() -> {
                        System.out.println("Task " + taskId + " on " + Thread.currentThread().getName());
                    });
        }

        // Wait for all threads to complete
        for (Thread thread : threads) {
            thread.join();
        }
        System.out.println();
    }

    // Example 3: Using Virtual Thread Executor
    public static void example3VirtualThreadExecutor() throws InterruptedException {
        System.out.println("Example 3: Virtual Thread Executor");

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 10; i++) {
                final int taskId = i;
                executor.submit(() -> {
                    System.out.println("Task " + taskId + " executed on " + Thread.currentThread().getName());
                });
            }
        }
        System.out.println();
    }

    // Example 4: Simulate I/O-bound work
    public static void example4ComparePerformance() throws InterruptedException {
        System.out.println("Example 4: Virtual Threads for I/O-bound Work (5 tasks with 500ms delay each)");

        long startTime = System.currentTimeMillis();

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 5; i++) {
                final int taskId = i;
                executor.submit(() -> {
                    try {
                        System.out.println("Task " + taskId + " started");
                        Thread.sleep(500);  // Simulate I/O operation
                        System.out.println("Task " + taskId + " completed");
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }
        }

        long duration = System.currentTimeMillis() - startTime;
        System.out.println("Total time: " + duration + "ms (should be ~500ms, not 2500ms)");
        System.out.println();
    }
}
