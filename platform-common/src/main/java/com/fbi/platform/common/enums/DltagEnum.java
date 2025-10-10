package com.fbi.platform.common.enums;

import lombok.Getter;

public enum DltagEnum {

    COM_REQUEST_IN("_com_request_in"),

    COM_REQUEST_OUT("_com_request_out"),

    COM_THRIFT_SUCCESS("_com_thrift_success"),

    COM_THRIFT_FAILURE("_com_thrift_failure"),

    COM_HTTP_SUCCESS("_com_http_success"),

    COM_HTTP_FAILURE("_com_http_failure"),

    COM_MYSQL_SUCCESS("_com_mysql_success"),

    COM_MYSQL_FAILURE("_com_mysql_failure"),

    COM_REDIS_SUCCESS("_com_redis_success"),

    COM_REDIS_FAILURE("_com_redis_failure"),

    COM_DUBBO_SUCCESS("_com_dubbo_success"),

    COM_DUBBO_FAILURE("_com_dubbo_failure"),

    DEFAULT("_jr_");

    @Getter
    private String value;

    DltagEnum(String value){
        this.value = value;
    }

}
