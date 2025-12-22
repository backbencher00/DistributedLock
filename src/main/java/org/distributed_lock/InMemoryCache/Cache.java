package org.distributed_lock.InMemoryCache;

import java.util.concurrent.TimeUnit;

public interface Cache {
    boolean put(String key, String val, Long duration, TimeUnit unit);
    void delete(String key);
    String get(String key);

}
