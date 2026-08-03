package com.utkrusht.concurrency.util;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LockRegistry {
    private final ConcurrentHashMap<String, Lock> lockMap = new ConcurrentHashMap<>();

    public Lock getLock(String resourceId) {
        return lockMap.computeIfAbsent(resourceId, k -> new ReentrantLock());
    }
}
