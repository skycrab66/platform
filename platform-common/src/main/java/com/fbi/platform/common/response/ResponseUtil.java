package com.fbi.platform.common.response;

import com.fbi.platform.common.enums.StatusCode;

/**
 * Created by yihaibo on 2025/9/08.
 */
public final class ResponseUtil {
    private ResponseUtil() {

    }

    public static PlatformResponse success() {
        return success(null);
    }

    public static <T> PlatformResponse<T> success(T data) {
        Response response = Response.create(StatusCode.SERVICE_RUN_SUCCESS);
        response.setData(data);
        return PlatformResponse.of(response);
    }
}
