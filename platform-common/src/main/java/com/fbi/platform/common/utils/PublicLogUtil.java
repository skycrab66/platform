package com.fbi.platform.common.utils;

import com.google.common.base.Joiner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Date;
import java.util.Map;
import java.util.TreeMap;

/**
 * Created by yihaibo on 2025/9/08.
 */
public class PublicLogUtil {
    private static final String publicAccessLogKey = "fbi_platform";

    protected static String equalStr = "=";
    protected static String concatStr = "||";

    private static final Logger publicLog = LoggerFactory.getLogger("public");

    protected static final Joiner.MapJoiner joiner = Joiner.on(concatStr).useForNull("").withKeyValueSeparator(equalStr);

    public static void accessLog(Map<String, String> publicMap) throws Exception {
        log(publicAccessLogKey, publicMap);
    }

    public static void log(String key, Map<String, String> publicMap) throws Exception {
        String temp = joiner.join(new TreeMap(publicMap));
        String log = key + "||timestamp=" + DateSyncUtils.formatDate(new Date(), DateSyncUtils.YYYYMMDDHHMMSS) + "||" + temp;
        publicLog.info(log);
    }
}
