package com.fbi.platform.biz.facade;

/**
 * Created by yihaibo on 2025/9/08.
 * 分布式锁实现
 */
public interface DistributeLock {
    /**
     * 获取锁
     * @param lockName 锁名称
     */
    void lock(String lockName);

    /**
     * 释放锁
     * @param lockName 锁名称
     */
    void unlock(String lockName);

    /**
     * 是否存在锁
     * @param lockName 锁名称
     * @return
     */
    boolean existLock(String lockName);

    /**
     * 是否可以进入锁（不存在锁、或自己持有锁）
     * @param lockName 锁名称
     * @return
     */
    boolean canEnterLock(String lockName);
}
