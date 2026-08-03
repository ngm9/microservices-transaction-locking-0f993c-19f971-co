### Task Overview
Utkrusht coordinates distributed transactions across multiple microservices that often require locking shared resources to ensure data consistency. Sporadically, the live system deadlocks when services lock resources in inconsistent orders under heavy load, leading to stuck workflows and business disruption. The TransactionCoordinator must be made deadlock-free, robust, and performant using modern Java concurrency and asynchronous patterns. Correct and optimized coordination is critical for high throughput in large-scale, multi-service architectures.

### Objectives
- Ensure transactions always acquire locks in a consistent, sorted order to eliminate deadlock scenarios.
- Implement timeout-based lock acquisition to prevent threads from blocking indefinitely.
- Integrate lock coordination into an asynchronous, CompletableFuture-based workflow for non-blocking execution.
- Add robust retry logic for transactions that fail due to lock timeouts, with proper delay and maximum retry count.
- Design code with thread safety, performance, and clarity, allowing for scalability and straightforward maintenance.

### How to Verify
- Validate that, under heavy concurrent execution, all transactions complete with either success or clear failure, and no thread remains blocked.
- Test that no deadlock is possible; repeated runs of the test should show no stuck transactions or starved threads.
- Confirm that when a transaction cannot acquire a necessary lock within the given timeout, it aborts gracefully and releases all previously held locks.
- Observe that retry logic is triggered appropriately, and after the maximum number of retries, transactions cleanly report failure.
- Assess source code structure for clear separation between lock management, transaction orchestration, and asynchronous execution.

### Helpful Tips
- Consider global lock acquisition ordering by resource IDs to prevent circular wait dependencies and deadlocks.
- Think about using non-blocking constructs for lock acquisition that avoid indefinitely waiting threads.
- Explore how CompletableFuture and ExecutorService can help orchestrate non-blocking, asynchronous workflows.
- Review strategies for releasing all acquired locks promptly if a transaction cannot proceed.
- Analyze retry mechanisms and backoff strategies for handling transient contention without overwhelming the system.
