package com.fbi.platform.common.enums;

import com.fbi.platform.common.response.Status;

public enum StatusCode implements Status {
    SERVICE_RUN_SUCCESS(0, "服务运行成功"),
    PARAMEMTER_VALIDATE_ILLEGAL(10001, "参数非法:%s"),
    PARAM_IS_EMPTY(10002, "参数%s不能为空"),
    DATA_NOT_EXIST(10003, "%s不存在"),
    DATA_ALREADY_EXIST(10003, "%s已存在"),
    JSON_FORMAT_ERROR(10004, "JSON格式不正确"),
    DATA_FORMAT_ERROR(10005, "数据格式化异常"),
    HTTP_ACESS_ERROR(20006, "HTTP访问异常"),
    DB_VIOLATION_ERROR(80001, "数据库约束检测失败"),
    SERVICE_RUN_ERROR(99999, "服务器忙,请稍后再试");

    private int status;
    private String msg;

    StatusCode(int status, String message) {
        this.status = status;
        this.msg = message;
    }

    @Override
    public boolean isSuccess() {
        return getStatus() == 0;
    }

    @Override
    public int getStatus() {
        return status;
    }

    @Override
    public String getCode() {
        return name();
    }

    @Override
    public String getMsg() {
        return msg;
    }

    @Override
    public String getMsg(Object... objects) {
        if (objects == null) {
            return getMsg();
        }

        return String.format(msg, objects);
    }
}