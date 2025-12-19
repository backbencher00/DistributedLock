package org.distributed_lock.distributedLock;

public enum LockType {
    /**
     * inventory update api takes min 200 microsec  to max 600 microsec so we will take 4000 microsec
     * which is equal to 100 mili sec for lockAredTime out time
     * and we will take  four times  the inventory update time for retry that is 2000 microsec
     * which is equal to 10 mili sec and 2 mili sec for lock acquired time
     */

    INVENTORY(4, 2,  8),
    INVENTORYV1(8, 4, 16 + System.currentTimeMillis()),
    /**
     * 2 sec  lock acquired (How long the lock lease will stay valid once acquired.)
     * 1 sec lock retry time (How long client waits between retry attempts)
     * 4 sec lockacquired time out (maximum allowed clock time to wait before giving up.)
     *
     */
    PLACEORDER(2, 1, 4);

    private final long lockAcquiredTimeDuration;
    private final long lockAcquiredTimeoutTimeDuration;
    private final long defaultRetryTimeDuration;

    LockType(long lockAcquiredTimeDuration, long defaultRetryTimeDuration, long lockAcquiredTimeoutTimeDuration) {
        this.lockAcquiredTimeDuration = lockAcquiredTimeDuration;
        this.lockAcquiredTimeoutTimeDuration = lockAcquiredTimeoutTimeDuration;
        this.defaultRetryTimeDuration = defaultRetryTimeDuration;
    }

    public long getLockAcquiredTimeDuration() {
        return lockAcquiredTimeDuration;
    }

    public long getDefaultRetryTimeDuration() {
        return lockAcquiredTimeoutTimeDuration;
    }

    public long getLockAcquiredTimeoutTimeDuration() {
        return defaultRetryTimeDuration;
    }
}
