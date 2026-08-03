package com.utkrusht.concurrency.service;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.*;

class TransactionCoordinatorTest {
    private static TransactionCoordinator coordinator;

    @BeforeAll
    static void setUp() {
        coordinator = new TransactionCoordinator();
    }

    @AfterAll
    static void tearDown() {
        coordinator.shutdown();
    }

    @Test
    void concurrentTransactionsOnSharedResources_NoDeadlocks_AllComplete() throws InterruptedException {
        int threadCount = 10;
        String[] resources = {"Resource-1", "Resource-2", "Resource-3", "Resource-4", "Resource-5"};
        ExecutorService pool = Executors.newFixedThreadPool(threadCount);
        List<CompletableFuture<Boolean>> futures = new CopyOnWriteArrayList<>();
        CountDownLatch latch = new CountDownLatch(threadCount);
        for (int i = 0; i < threadCount; i++) {
            int txNum = i + 1;
            List<String> txResources = Arrays.asList(resources[i % resources.length], resources[(i + 1) % resources.length]);
            CompletableFuture<Boolean> future = coordinator.executeTransactionAsync("TestTX-" + txNum, txResources);
            futures.add(future);
            future.whenComplete((result, ex) -> latch.countDown());
        }
        assertTrue(latch.await(30, TimeUnit.SECONDS));
        long successes = futures.stream().filter(f -> f.join()).count();
        long failures = futures.size() - successes;
        System.out.println("Successes: " + successes + ", Failures: " + failures);
        futures.forEach(f -> assertTrue(f.isDone()));
    }
}
