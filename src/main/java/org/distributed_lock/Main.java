package org.distributed_lock;

import org.distributed_lock.InMemoryCache.CacheData;
import org.distributed_lock.InMemoryCache.CacheEvictionScheduler;
import org.distributed_lock.InMemoryCache.CacheRepo;
import org.distributed_lock.InMemoryCache.InMemoryCache;

import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
       Thread t1 = new Thread(new CacheEvictionScheduler(CacheRepo.evictionData));
       t1.start();

        InMemoryCache cache = new InMemoryCache();
        cache.put("key1", "Sourabh", 2l, TimeUnit.MILLISECONDS);
        String val1 = cache.get("key1");
        System.out.println(val1);
        Thread.sleep(2l);

        String val2 = cache.get("key1");
        System.out.println(val2);

        cache.put("key2", "Shreya", 2l, TimeUnit.MILLISECONDS);
        String val3 = cache.get("key2");
        System.out.println(val3);
        cache.put("key3", "Udit", 2l, TimeUnit.MILLISECONDS);
        String val4 = cache.get("key3");
        System.out.println(val4);
        Thread.sleep(1l);
        String val5 = cache.get("key2");
        System.out.println(val5);

        String val6 = cache.get("key3");
        System.out.println(val6);

        CacheRepo.evictionData.offer(new CacheData("#", "#",10000000000000000l));



    }
}