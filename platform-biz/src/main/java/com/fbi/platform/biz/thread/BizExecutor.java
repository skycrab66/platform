package com.fbi.platform.biz.thread;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.fbi.platform.common.utils.ThreadUtil;
import org.springframework.stereotype.Component;

import javax.annotation.PreDestroy;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * Created by yihaibo on 2025/9/08.
 */
@Component
public class BizExecutor {
    private static final int BIZ_POOL_SIZE = 40;

    /**
     * 业务线程池
     */
    private ThreadPoolExecutor bizExecutor = new ThreadPoolExecutor(
            BIZ_POOL_SIZE,
            BIZ_POOL_SIZE,
            0,
            TimeUnit.SECONDS,
            new LinkedBlockingQueue<>(),
            new ThreadFactoryBuilder().setNameFormat("biz-pool-%d").build(),
            new ThreadPoolExecutor.CallerRunsPolicy()
    );


    @PreDestroy
    public void destory() {
        ThreadUtil.shutdownGracefully(bizExecutor, 10, TimeUnit.SECONDS);
    }


    public void execute(Runnable runnable) {
        bizExecutor.execute(runnable);
    }
}
