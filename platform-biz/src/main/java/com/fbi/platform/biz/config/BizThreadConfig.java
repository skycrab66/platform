package com.fbi.platform.biz.config;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.fbi.platform.common.utils.ThreadUtil;
import lombok.Getter;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PreDestroy;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * Created by yihaibo on 2025/9/08.
 */
@Configuration
public class BizThreadConfig {

    private static final int BIZ_POOL_SIZE = 40;

    /**
     * 业务线程池
     */
    @Getter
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

}
