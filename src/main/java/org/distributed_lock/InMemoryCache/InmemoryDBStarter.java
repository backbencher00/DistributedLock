package org.distributed_lock.InMemoryCache;

public class InmemoryDBStarter {
    public static Thread evictionThread;
    public static void start(){
        CacheEvictionScheduler scheduler = new CacheEvictionScheduler();
    }

}
