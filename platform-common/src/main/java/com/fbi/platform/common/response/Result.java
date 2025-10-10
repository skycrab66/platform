package com.fbi.platform.common.response;

import com.fbi.platform.common.exception.NestedRuntimeException;
import com.fbi.platform.common.utils.JsonUtil;
import lombok.Data;

/**
 * 统一结果封装类
 * @param <T> 数据类型
 */
@Data
public class Result<T> implements ResultSupport<T> {
    /** 状态 */
    private boolean success = true;
    /** 状态码 例如:0-正常；-1-缺少参数；-3-接口异常 */
    private int status;
    /** 错误码 */
    private String code;
    /** 状态消息 */
    private String msg;
    private T data;

    /** 构造函数 */
    public Result() {
        super();
    }

    /**
     * 设置状态码
     *
     * @param status 状态码
     */
    public static Result create(Status status) {
        return create(status.isSuccess(), status.getStatus(), status.getCode(), status.getMsg());
    }

    /**
     * 根据异常设置状态码
     *
     * @param e 异常
     */
    public static Result create(NestedRuntimeException e) {
        return create(false, e.getStatus(), e.getCode(), e.getMsg());
    }

    /**
     * 设置状态码
     *
     * @param status 状态码
     */
    public static Result create(boolean success, int status, String errorCode, String message) {
        Result result = new Result();
        result.setSuccess(success);
        result.setStatus(status);
        result.setCode(errorCode);
        result.setMsg(message);

        return result;
    }

    /**
     * 设置状态码
     *
     * @param status   状态码
     * @param messages 替换文本
     */
    public static Result create(Status status, String... messages) {
        return create(status.isSuccess(), status.getStatus(), status.getCode(), status.getMsg(), messages);
    }

    /**
     * 设置状态码
     *
     * @param status   状态码
     * @param messages 替换文本
     */
    public static Result create(boolean success, int status, String errorCode, String message, String... messages) {
        Result result = new Result();

        result.setSuccess(success);
        result.setStatus(status);
        result.setCode(errorCode);
        if (message != null && message.contains("%s")) {
            if (messages != null) {
                message = String.format(message, (Object[]) messages);
            }
            // 无替换文本
            else {
                message = message.replaceAll("%s", "");
            }
        }
        result.setMsg(message);

        return result;
    }

    @Override
    public String toString() {
        return JsonUtil.toJson(this);
    }
}
