package org.distributed_lock.InMemoryCache;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.PriorityBlockingQueue;

public class CacheRepo {
    public static final ConcurrentHashMap<String, CacheData> redis = new ConcurrentHashMap<>();
    public static final PriorityBlockingQueue<CacheData> evictionData =
            new PriorityBlockingQueue<>(1000,
                    (d1, d2) -> Long.compare(d1.ttl, d2.ttl)
            );

}
