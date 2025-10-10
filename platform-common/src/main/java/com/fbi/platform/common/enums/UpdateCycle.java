package com.fbi.platform.common.enums;

import com.fbi.platform.common.exception.ExceptionUtil;
import lombok.Getter;

import java.util.Arrays;

import static com.fbi.platform.common.enums.StatusCode.PARAMEMTER_VALIDATE_ILLEGAL;

/**
 * Created by yihaibo on 2025/9/08.
 */
public enum UpdateCycle implements DescEnum {
    /**
     * 实时更新
     */
    T0(1, "T+0"),
    /**
     * 延迟一天更新
     */
    T1(2, "T+1"),
    T2(3, "T+2"),
    T3(4, "T+3")
    ;
    @Getter
    private int id;

    @Getter
    private String desc;

    UpdateCycle(int id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static UpdateCycle valueOf(int id) {
        return Arrays.stream(values()).filter(d -> d.getId() == id).findFirst()
                .orElseThrow(ExceptionUtil.elseThrow(PARAMEMTER_VALIDATE_ILLEGAL, "无效UpdateCycle," + id));
    }

}
