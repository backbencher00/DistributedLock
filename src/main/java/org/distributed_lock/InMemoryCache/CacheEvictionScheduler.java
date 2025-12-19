package org.distributed_lock.InMemoryCache;

import java.util.concurrent.PriorityBlockingQueue;

public class CacheEvictionScheduler implements Runnable{

    private volatile boolean running = true;
    public void stop(){
        running =  false;
    }
    @Override
    public void run() {
        while(running){
            evict();
        }
    }

    private void evict(){
        PriorityBlockingQueue<CacheData> window = CacheRepo.evictionData;
        long now = System.currentTimeMillis();
        while(!window.isEmpty() && now >= window.peek().ttl){
            CacheData cacheData = window.poll();
            CacheRepo.redis.remove(cacheData.key);
            System.out.println("cache data is evicted with key : " + cacheData.key);
        }
    }
}
