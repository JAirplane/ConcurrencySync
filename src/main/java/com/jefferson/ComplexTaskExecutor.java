package com.jefferson;

import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;

public class ComplexTaskExecutor {

    private final AtomicLong total = new AtomicLong(0);

    public void executeTasks(int numberOfTasks) {
        CyclicBarrier barrier = new CyclicBarrier(numberOfTasks, this::showTotal);

        ExecutorService executor = Executors.newFixedThreadPool(numberOfTasks);

        for(int i = 1; i <= numberOfTasks; i++) {
            executor.execute(new ComplexTask(i, barrier, this));
        }

        executor.shutdown();
    }

    public void addResult(long result) {
        total.addAndGet(result);
    }

    private void showTotal() {
        System.out.println("The total is " + total.get());
    }
}
