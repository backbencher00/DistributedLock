package org.distributed_lock.InMemoryCache;

import java.util.concurrent.TimeUnit;

public class CacheData {
    public Long ttl;// time to live
    public String key;
    public String val;
    public CacheData(final String key, final String val, final Long ttl){
        this.ttl = ttl;
        this.key = key;
        this.val = val;
    }
}
