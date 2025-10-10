package com.fbi.platform.common.response;

/**
 * 结果支持接口
 * @param <T> 数据类型
 */
public interface ResultSupport<T> {

    /**
     * 是否成功
     * @return boolean
     */
    boolean isSuccess();

    /**
     * 获取状态码
     * @return int
     */
    int getStatus();

    /**
     * 获取错误码
     * @return String
     */
    String getCode();

    /**
     * 获取消息
     * @return String
     */
    String getMsg();

    /**
     * 获取数据
     * @return T
     */
    T getData();

    /**
     * 设置是否成功
     * @param success boolean
     */
    void setSuccess(boolean success);

    /**
     * 设置状态码
     * @param status int
     */
    void setStatus(int status);

    /**
     * 设置错误码
     * @param code String
     */
    void setCode(String code);

    /**
     * 设置消息
     * @param msg String
     */
    void setMsg(String msg);

    /**
     * 设置数据
     * @param data T
     */
    void setData(T data);
}

