package com.utkrusht.concurrency.service;

import com.utkrusht.concurrency.util.LockRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TransactionCoordinator {
    private final LockRegistry lockRegistry = new LockRegistry();
    private final ExecutorService executor = Executors.newFixedThreadPool(10);
    private static final Logger logger = LoggerFactory.getLogger(TransactionCoordinator.class);

    /**
     * Submits a transaction for asynchronous execution. Should acquire locks, perform operation, and handle rollback on failure.
     * Must be implemented to:
     *   - Acquire locks in sorted order by resource ID, using tryLock(timeout) for each
     *   - On failure, release all acquired locks and abort
     *   - Wrap all logic in CompletableFuture and retry on timeout up to 3 times
     */
    public CompletableFuture<Boolean> executeTransactionAsync(String transactionId, List<String> resourceIds) {
        // Starter code provided for context; logic to be completed
        return CompletableFuture.supplyAsync(() -> {
            logger.info("Starting transaction {} for resources {}", transactionId, resourceIds);
            // The implementation of ordered locking, timeout handling, retries should go here
            throw new UnsupportedOperationException("Implement transaction execution as per requirements");
        }, executor);
    }

    public void shutdown() {
        executor.shutdownNow();
    }
}
