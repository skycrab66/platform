package com.fbi.platform.biz.jobhandler;

import com.xxl.job.core.biz.model.ReturnT;
import com.xxl.job.core.handler.annotation.XxlJob;
import com.xxl.job.core.log.XxlJobLogger;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * Created by yihaibo on 2025/9/08.
 */
@Component
@Slf4j
public class DemoxxlJob {

  /**
   * 1、简单任务示例（Bean模式）
   */
  @XxlJob("demoJobHandler")
  public ReturnT<String> demoJobHandler(String param) throws Exception {
    XxlJobLogger.log("param:" + param);
    XxlJobLogger.log("XXL-JOB, Hello World.");

    if(true) {
      return new ReturnT<String>(100, "失败");
    }


    for (int i = 0; i < 5; i++) {
      XxlJobLogger.log("beat at:" + i);
      TimeUnit.SECONDS.sleep(2);
      throw new Exception("eeee");
    }
    return ReturnT.FAIL;
  }
}
