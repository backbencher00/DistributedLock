package org.distributed_lock.distributedLock;

import java.util.concurrent.ConcurrentHashMap;

public class RedisRepo {
    public static final ConcurrentHashMap<String, String> cache = new ConcurrentHashMap<>();
}
