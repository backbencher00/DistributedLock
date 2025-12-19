package org.distributed_lock;

import org.distributed_lock.InMemoryCache.CacheEvictionScheduler;
import org.distributed_lock.InMemoryCache.InMemoryCache;
import org.distributed_lock.distributedLock.IRedisLock;
import org.distributed_lock.distributedLock.LockType;
import org.distributed_lock.distributedLock.RedisLock;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println(".....starting the distributed locking");

        IRedisLock lock = new RedisLock();

        CacheEvictionScheduler scheduler = new CacheEvictionScheduler();
        Thread evictionThread = new Thread(scheduler);
        evictionThread.start();   // <-- background eviction thread

        InMemoryCache cache = new InMemoryCache();
//        cache.put("key1", "sourabh", 1l, TimeUnit.SECONDS);
//        String val1 = cache.get("key1");
//        System.out.println(val1);
//        cache.put("key2", "shreya", 1l, TimeUnit.SECONDS);
//        String val2 = cache.get("key2");
//        System.out.println(val2);
//
//        cache.put("key3", "udit", 1l, TimeUnit.SECONDS);
//        String val3 = cache.get("key3");
//        System.out.println(val3);
//
//        Thread.sleep(500l);
//        String val4 = cache.get("key1");
//        System.out.println(val4);
//         String val5 = cache.get("key2");
//        System.out.println(val5);
//        String val6 = cache.get("key3");
//        System.out.println(val6);
//        System.out.println(".....stoping the distributed locking");
        lock.acquireLock(Arrays.asList("key1", "key2"),LockType.PLACEORDER);
        String val7 = cache.get("key1");
        System.out.println(val7);
        String val8 = cache.get("key2");
        System.out.println(val8);

        lock.releaseLock(Arrays.asList("key1"));

        String val9 = cache.get("key1");
        System.out.println(val9);

    }
}