package com.fbi.platform.biz.response;

/**
 * Created by yihaibo on 2025/9/08.
 */
public interface BaseResponse<T> {
    /**
     * 业务含义是否成功
     * @return
     */
    boolean isSuccess();
    T getData();
}
