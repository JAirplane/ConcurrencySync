package com.jefferson;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ThreadLocalRandom;

public class ComplexTask implements Runnable{

    private final int taskId;
    private long result;
    private final ComplexTaskExecutor executor;

    private final CyclicBarrier barrier;

    public ComplexTask(int taskId, CyclicBarrier barrier, ComplexTaskExecutor executor) {
        this.taskId = taskId;
        this.barrier = barrier;
        this.executor = executor;
    }

    public long execute() throws InterruptedException {
        Thread.sleep(1000);
        return ThreadLocalRandom.current().nextLong(1000L);
    }

    @Override
    public void run() {
        try {
            System.out.println("Task: " + taskId + " execution started");
            result = execute();
            System.out.println("Task: " + taskId + " got result: " + result);
            executor.addResult(result);
            barrier.await();
        } catch (InterruptedException | BrokenBarrierException e) {
            Thread.currentThread().interrupt();
            System.out.println("Task in Thread: " + Thread.currentThread().getName() + "interrupted");
        }
    }
}
