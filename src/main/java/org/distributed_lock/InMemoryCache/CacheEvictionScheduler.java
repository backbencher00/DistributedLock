package org.distributed_lock.InMemoryCache;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.PriorityBlockingQueue;

public class CacheEvictionScheduler implements Runnable{
    private PriorityBlockingQueue<CacheData> window =
            new PriorityBlockingQueue<>(1000,
                    (d1, d2) -> Long.compare(d1.ttl, d2.ttl)
            );

    private volatile boolean running = true;

    public CacheEvictionScheduler( PriorityBlockingQueue<CacheData> redis) {
        this.window = redis;
    }

    @Override
    public void run() {
        while(true){
            if(!window.isEmpty() && window.peek().key.equals("#")){
                break;
            }
            try {
                CacheData next = window.peek();
                if(next != null){
                    long delay = next.ttl - System.currentTimeMillis();
                    if(delay > 0) Thread.sleep(delay);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            try {
                evict();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private void evict() throws InterruptedException {

        while(!window.isEmpty() && System.currentTimeMillis() >= window.peek().ttl){
            CacheData cacheData = window.poll();
            if(cacheData == null || cacheData.val == null || cacheData.key == null){
                throw new RuntimeException("Invalid Data");
            }
            CacheRepo.redis.remove(cacheData.key);
            System.out.println("eviction key : " + cacheData.key);
        }


    }
}
