package org.distributed_lock.distributedLock;

import org.distributed_lock.InMemoryCache.Cache;
import org.distributed_lock.InMemoryCache.InMemoryCache;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;


/**
 * @author : Sourabh Singh
 * @implNote : A distributed locking class which will use in taggd.com to lock the request,
 * which will help to avoid collision between to concurrent request
 * there are 4 argument passing
 * 1. keys (On which we are taking lock )
 * 2. lock acquired time (total time to acquire the lock),
 * 3. default retry time (if key not locked in one shot there is retry time  to take lock again ),
 * 4. lockacquiredTimeout time we can retry for certain amount of time after we will through exception)
 * which we can pass in the lock acquire function for
 * @Db : Redis for caching the locked keys
 * @keys : product skus
 */

public class RedisLock implements IRedisLock {
    private final Cache cache = new InMemoryCache();
    public void releaseLock(List<String> keys) {
        for (String it : keys) cache.delete(it);
    }

    public boolean acquireLock(final List<String> keys, LockType lock) {

        List<String> lockNotAcquiredKeys = new ArrayList<String>(); //list to track key which has not acquired lock
        List<String> lockAcquiredKeys = new ArrayList<String>();// list to track key on which lock has been acquired
        /**
         * try to acquire lock on all the keys
         */
        for (String key : keys) {
            Boolean lockAquired;
            lockAquired = cache.put(key, key, lock.getLockAcquiredTimeDuration(), TimeUnit.MILLISECONDS);
            if (lockAquired.equals(Boolean.FALSE)) lockNotAcquiredKeys.add(key);
            else lockAcquiredKeys.add(key);
        }
        /**
         * partial lock is not allowed
         * if all the keys not get the lock then Rollback already acquired locks
         */
        if (!lockNotAcquiredKeys.isEmpty()) {
            releaseLock(lockAcquiredKeys);
            //this is wait before retry to take the lock
            sleep(lock.getDefaultRetryTimeDuration());
            if (System.currentTimeMillis() >= lock.getLockAcquiredTimeoutTimeDuration()) {
                return false;
            }
            //retry recursively
            acquireLock(keys, lock);
        }
        return true;
    }

    private static void sleep(final long sleepTimeMillis) {
        try {
            Thread.sleep(sleepTimeMillis);
        } catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
