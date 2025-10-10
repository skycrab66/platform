package com.fbi.platform.common.enums;

import com.fbi.platform.common.exception.ExceptionUtil;
import lombok.Getter;

import java.util.Arrays;

import static com.fbi.platform.common.enums.StatusCode.PARAMEMTER_VALIDATE_ILLEGAL;

/**
 * Created by yihaibo on 2025/9/08.
 */
public enum State implements DescEnum {
    Editing(1, "编辑中"),
    Enable(2, "生效中"),
    ;

    @Getter
    private int id;

    @Getter
    private String desc;

    State(int id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static State valueOf(int id) {
        return Arrays.stream(values()).filter(d -> d.getId() == id).findFirst()
                .orElseThrow(ExceptionUtil.elseThrow(PARAMEMTER_VALIDATE_ILLEGAL, "无效State," + id));
    }
}
