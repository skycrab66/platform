package com.fbi.platform.module.response;

import com.fbi.platform.common.enums.DataType;
import com.fbi.platform.common.enums.Domain;
import com.fbi.platform.common.enums.State;
import com.fbi.platform.common.enums.UpdateCycle;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * Created by yihaibo on 2025-09-08
 */
@Data
@Builder
public class TagQueryResponse {
    @ApiModelProperty(value = "标签主键id", required = true)
    private Long tagId;

    @ApiModelProperty(value = "标签域，司机标签还是乘客标签", required = true)
    private Domain domain;

    @ApiModelProperty(value = "标签code", required = true)
    private String tagCode;

    @ApiModelProperty(value = "标签名称", required = true)
    private String tagName;

    @ApiModelProperty(value = "标签状态", required = true)
    private State state;

    @ApiModelProperty(value = "累计使用次数", required = true)
    private Long totalUseCount;

    @ApiModelProperty(value = "是否为算法输出（0否，1是）", required = true)
    private Integer isMiningTag;

    @ApiModelProperty(value = "标签使用说明", required = true)
    private String manualInstruction;

    @ApiModelProperty(value = "标签关联wiki", required = true)
    private String wiki;

    @ApiModelProperty(value = "标签更新频率", required = true)
    @NotNull
    private UpdateCycle updateCycle;

    @ApiModelProperty(value = "更新说明", required = true)
    private String updateExplain;

    @ApiModelProperty(value = "数据类型", required = true)
    private DataType dataType;

    @ApiModelProperty(value = "数据类型是资源类型时有资源id，否则没有该字段")
    private Integer resourceId;

    @ApiModelProperty(value = "支持操作类型，1为等于和不等于 2为常见6种运算", required = true)
    private Integer operator;
}