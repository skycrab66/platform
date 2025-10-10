package com.fbi.platform.biz.jobhandler;

import com.fbi.platform.common.utils.MdcUtil;
import com.xxl.job.core.log.XxlJobLogger;

/**
 * Created by yihaibo on 2025/9/08.
 */
public final class XxlJobUtil {
    private XxlJobUtil() {
    }

    public static void setTraceId() {
        MdcUtil.setRandomTraceId();
        XxlJobLogger.log("traceId:{}", MdcUtil.getTraceId());
    }
}
