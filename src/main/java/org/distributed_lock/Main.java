package org.distributed_lock;

import org.distributed_lock.InMemoryCache.CacheEvictionScheduler;
import org.distributed_lock.distributedLock.IRedisLock;
import org.distributed_lock.distributedLock.LockType;
import org.distributed_lock.distributedLock.RedisLock;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println(".....starting the distributed locking");

        IRedisLock lock = new RedisLock();

        CacheEvictionScheduler scheduler = new CacheEvictionScheduler();
        Thread evictionThread = new Thread(scheduler);
        evictionThread.start();   // <-- background eviction thread

        List<String> keys = new ArrayList<>();
        keys.add("key1");
        keys.add("key2");
        lock.acquireLock(keys, LockType.PLACEORDER);

        List<String> keys1 = new ArrayList<>();
        keys1.add("key2");
        keys1.add("key3");

        if(lock.acquireLock(keys1, LockType.PLACEORDER)){
           System.out.println("not able to get the lock on the keys");
        }

        scheduler.stop(); // stop eviction loop

        System.out.println(".....closing the distributed locking");
    }
}