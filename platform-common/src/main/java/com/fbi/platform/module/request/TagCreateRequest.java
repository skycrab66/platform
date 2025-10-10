package com.fbi.platform.module.request;

import com.fbi.platform.common.enums.DataType;
import com.fbi.platform.common.enums.Domain;
import com.fbi.platform.common.enums.State;
import com.fbi.platform.common.enums.UpdateCycle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.NotBlank;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 创建标签请求
 */
@ApiModel(description = "标签")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TagCreateRequest {
    @ApiModelProperty(value = "标签主键id，修改请提供此值")
    private Long tagId;

    @ApiModelProperty(value = "标签域，司机标签还是乘客标签", required = true)
    @NotNull(message = "标签域必填")
    private Domain domain;

    @ApiModelProperty(value = "标签code", required = true)
    @NotBlank
    private String tagCode;

    @ApiModelProperty(value = "标签名称", required = true)
    @NotBlank
    private String tagName;

    @ApiModelProperty(value = "标签开发人员", required = true)
    @NotBlank
    private String owner;

    @ApiModelProperty(value = "是否为算法输出（0否，1是）", required = true)
    @Max(1)
    @Min(0)
    private Integer isMiningTag;

    @ApiModelProperty(value = "标签使用说明", required = true)
    @NotNull
    private String manualInstruction;

    @ApiModelProperty(value = "标签关联wiki", required = true)
    private String wiki;

    @ApiModelProperty(value = "标签状态", required = true)
    @NotNull
    private State state;

    @ApiModelProperty(value = "标签一级分类id", required = true)
    @NotNull
    private Integer firstCategoryId;

    @ApiModelProperty(value = "标签二级分类id", required = true)
    @NotNull
    private Integer secondCategoryId;

    @ApiModelProperty(value = "标签更新频率", required = true)
    @NotNull
    private UpdateCycle updateCycle;

    @ApiModelProperty(value = "更新说明", required = true)
    @NotNull
    private String updateExplain;

    @NotNull
    @ApiModelProperty(value = "数据类型", required = true)
    private DataType dataType;

    @ApiModelProperty(value = "如果是枚举类型，提供枚举列表")
    private List<EnumEntry> enumEntries;

    @ApiModelProperty(value = "如果是资源类型，请提供资源id")
    private Integer resourceId;

    @ApiModel(description = "枚举值对象")
    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class EnumEntry {
        @ApiModelProperty(value = "枚举名称", required = true)
        @NotBlank
        private String name;

        @ApiModelProperty(value = "枚举编码", required = true)
        @NotBlank
        private String code;
    }

    @ApiModelProperty(value = "支持操作类型，1为等于和不等于 2为常见6种运算", required = true)
    @NotNull
    private Integer operator;
}
