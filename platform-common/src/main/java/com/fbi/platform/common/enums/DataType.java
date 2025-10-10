package com.fbi.platform.common.enums;

import com.fbi.platform.common.exception.ExceptionUtil;
import lombok.Getter;

import java.util.Arrays;

import static com.fbi.platform.common.enums.StatusCode.PARAMEMTER_VALIDATE_ILLEGAL;

/**
 * Created by yihaibo on 2025/9/08.
 */
public enum DataType implements DescEnum {
    NumberType(1, "数字"),
    DateType(2, "日期"),
    BooleanType(3, "是否"),
    StringType(4, "文本"),
    Enumeration(5, "自定义枚举类型"),
    /**
     * 具有数据字典
     */
    Resouce(6, "自动枚举类型")
    ;

    @Getter
    private int id;

    @Getter
    private String desc;

    DataType(int id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static DataType valueOf(int id) {
        return Arrays.stream(values()).filter(d -> d.getId() == id).findFirst()
                .orElseThrow(ExceptionUtil.elseThrow(PARAMEMTER_VALIDATE_ILLEGAL, "无效DataType," + id));
    }


}
