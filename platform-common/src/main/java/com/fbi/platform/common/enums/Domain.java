package com.fbi.platform.common.enums;

import com.fbi.platform.common.exception.ExceptionUtil;
import lombok.Getter;

import java.util.Arrays;

import static com.fbi.platform.common.enums.StatusCode.PARAMEMTER_VALIDATE_ILLEGAL;

/**
 * Created by yihaibo on 2025/9/08.
 */
public enum Domain implements DescEnum {
    Driver(1, "司机标签"),
    Passenger(2, "乘客标签"),
    Realtime(3, "实时特征"),
    ;

    @Getter
    private int id;

    @Getter
    private String desc;

    Domain(int id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static Domain valueOf(int id) {
        return Arrays.stream(values()).filter(d -> d.getId() == id).findFirst()
                .orElseThrow(ExceptionUtil.elseThrow(PARAMEMTER_VALIDATE_ILLEGAL, "无效标签域," + id));
    }
}
