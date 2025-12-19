package org.distributed_lock.distributedLock;

import java.util.List;

public interface IRedisLock {
    void releaseLock(List<String> keys);
    boolean acquireLock(List<String> keys, LockType type);
}
