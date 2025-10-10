package com.fbi.platform.module.request;

import com.fbi.platform.common.enums.Domain;
import com.fbi.platform.common.enums.State;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * Created by yihaibo on 2025-09-08.
 * 标签查询请求
 */
@ApiModel(description = "标签查询")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TagQueryRequest {
    @ApiModelProperty(value = "标签域", required = true)
    @NotNull
    private Domain domain;

    @ApiModelProperty(value = "标签一级分类id")
    private Integer firstCategoryId;

    @ApiModelProperty(value = "标签二级分类id")
    private Integer secondCategoryId;

    @ApiModelProperty(value = "标签名称")
    private String tagName;

    @ApiModelProperty(value = "标签code")
    private String tagCode;

    @ApiModelProperty(value = "标签状态")
    private State state;

    @ApiModelProperty(value = "用户名称")
    private String userName;
}
