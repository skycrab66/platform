package com.fbi.platform.common.utils;

import lombok.extern.slf4j.Slf4j;

import java.util.UUID;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Created by yihaibo on 2025/9/08.
 */
@Slf4j
public final class CommonUtil {
    private CommonUtil() {
    }

    public static <T, R> Supplier<R> bind(Function<T,R> fn, T val) {
        return () -> fn.apply(val);
    }

    public static String uuid() {
       return UUID.randomUUID().toString().replaceAll("-", "");
    }

}
