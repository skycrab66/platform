package com.fbi.platform.biz.facade.impl;

import com.fbi.platform.biz.facade.DistributeLock;
import com.fbi.platform.common.log.Logging;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;

import javax.annotation.Resource;

/**
 * Created by yihaibo on 2025/9/08.
 */
//@Component
@Logging
public class RedisDistributeLockImpl implements DistributeLock {

    private static final long LOCK_NOT_EXIST_TTL = -2;

    @Resource
    private RedissonClient redissonClient;

    @Override
    public void lock(String lockName) {
        getLock(lockName).lock();
    }

    @Override
    public void unlock(String lockName) {
        getLock(lockName).unlock();
    }

    @Override
    public boolean existLock(String lockName) {
        return getLock(lockName).remainTimeToLive() != LOCK_NOT_EXIST_TTL;
    }

    /**
     * 是否可以进入锁（不存在锁、或自己持有锁）
     * @param lockName 锁名称
     * @return
     */
    @Override
    public boolean canEnterLock(String lockName) {
        return !existLock(lockName) || getLock(lockName).isHeldByCurrentThread();
    }

    private RLock getLock(String lockName) {
        return redissonClient.getLock(lockName);
    }
}
