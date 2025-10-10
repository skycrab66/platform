package com.fbi.platform.biz.response;

import lombok.Data;

import java.util.Objects;

/**
 * Created by yihaibo on 2025/9/08.
 */
@Data
public class BigDataResponse<T> implements BaseResponse<T> {
    private Integer status;
    private String msg;
    private T data;

    @Override
    public boolean isSuccess() {
        return Objects.nonNull(status) && status.equals(0);
    }
}
