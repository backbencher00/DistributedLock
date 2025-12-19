package org.distributed_lock.InMemoryCache;

import java.util.concurrent.TimeUnit;

public class InMemoryCache implements Cache{
    @Override
    public boolean put(String key, String val, Long duration, TimeUnit unit) {
        if(CacheRepo.redis.containsKey(key))return false;
        Long ttl =  getTimeInMillis(duration, unit);
        CacheData cacheData = new CacheData(key,val, ttl);
        CacheRepo.redis.put(key, cacheData);
        CacheRepo.evictionData.offer(cacheData);
        return true;
    }

    @Override
    public void delete(String key) {
        if(!CacheRepo.redis.containsKey(key))return;
        CacheRepo.redis.remove(key);
    }

    @Override
    public String get(String key) {
        if(!CacheRepo.redis.containsKey(key)){
            throw new RuntimeException("key not present for key : " + key);
        }
        return CacheRepo.redis.get(key).val;
    }

    private static Long getTimeInMillis(Long duration, TimeUnit unit){
        Long durationInSecond = 0l;
        if(TimeUnit.MILLISECONDS.equals(unit)){
            durationInSecond = duration;
        }
        else if(TimeUnit.SECONDS.equals(unit)){
            durationInSecond = duration*1000;
        }
        else if(TimeUnit.MINUTES.equals(unit)){
            durationInSecond = duration*60*1000;
        }
        else if(TimeUnit.HOURS.equals(unit)){
            durationInSecond = duration*60*60*1000;
        } else if(TimeUnit.DAYS.equals(unit)){
            durationInSecond = duration*24*60*60*1000;
        }else throw  new RuntimeException("Time Unit is invalid");

        return System.currentTimeMillis() + durationInSecond;
    }
}
