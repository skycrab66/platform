package com.fbi.platform.common.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * Created by yihaibo on 2025/9/08.
 */
@Data
@Builder
@AllArgsConstructor
public class PlatformResponse<T> {
    private Integer errorCode;
    private String errorMsg;
    private T data;

    private PlatformResponse() {

    }

    public static <T> PlatformResponse of(Response<T> response) {
        return PlatformResponse.builder()
                .errorCode(response.getStatus())
                .errorMsg(response.getMsg())
                .data(response.getData())
                .build();
    }
}
