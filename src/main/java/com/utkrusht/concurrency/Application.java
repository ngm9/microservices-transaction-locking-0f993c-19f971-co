package com.utkrusht.concurrency;

import com.utkrusht.concurrency.service.TransactionCoordinator;
import java.util.Arrays;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        TransactionCoordinator coordinator = new TransactionCoordinator();
        // Example: Simulate a single transaction, ServiceA trying to lock Resource-1 then Resource-2
        List<String> resources = Arrays.asList("Resource-1", "Resource-2");
        coordinator.executeTransactionAsync("ServiceA-TX", resources)
            .thenAccept(success -> {
                if (success) {
                    System.out.println("Transaction succeeded.");
                } else {
                    System.out.println("Transaction failed or rolled back.");
                }
            });
    }
}
