package com.fbi.platform.common.utils;

import com.fbi.platform.common.consts.CommonConst;
import org.slf4j.MDC;
import org.springframework.util.StringUtils;
import java.util.UUID;

/**
 * Created by yihaibo on 2025/9/08.
 */
public final class MdcUtil {
    private MdcUtil() {

    }

    public static String getTraceId(){
        return MDC.get(CommonConst.TRACE_ID);
    }

    public static String getSpanId(){
        return MDC.get(CommonConst.SPAN_ID);
    }

    public static void setTraceId(String traceId) {
        if (StringUtils.isEmpty(traceId)){
            MDC.put(CommonConst.TRACE_ID,generateRandomId());
        }else{
            MDC.put(CommonConst.TRACE_ID, traceId);
        }

    }

    public static void setSpanId(String spanId){
        if (StringUtils.isEmpty(spanId)){
            MDC.put(CommonConst.SPAN_ID, generateRandomId());
        }else{
            MDC.put(CommonConst.SPAN_ID, spanId);
        }
    }

    public static void setRandomTraceId() {
        setTraceId(generateRandomId());
    }

    public static void setRandomSpanid(){
        setSpanId(generateRandomId());
    }

    public static String generateRandomId() {
        return UUID.randomUUID().toString().replaceAll("-", "");
    }

    public static void setDltag(String dltag){
        MDC.put(CommonConst.DLTAG, dltag);
    }

}
