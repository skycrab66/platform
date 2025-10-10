package com.fbi.platform.api.web.controller;

import com.fbi.platform.biz.flow.TagFlow;
import com.fbi.platform.common.log.Logging;
import com.fbi.platform.common.response.ResponseUtil;
import com.fbi.platform.common.response.PlatformResponse;
import com.fbi.platform.module.request.TagCreateRequest;
import com.fbi.platform.module.request.TagQueryRequest;
import com.fbi.platform.module.response.TagQueryResponse;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;

/**
 * Created by yihaibo on 2025/9/08.
 */
@RestController
@Api(description = "标签管理")
@Logging
@Slf4j
@Validated
public class TagController {
    @Autowired
    private TagFlow tagFlow;

    @ApiOperation(value = "新建标签")
    @PostMapping("/tags")
    public PlatformResponse createTag(@Valid @RequestBody TagCreateRequest tagCreateRequest) {
        tagFlow.create(tagCreateRequest);
        return ResponseUtil.success();
    }

    @ApiOperation(value = "更新标签")
    @PutMapping("/tags")
    public PlatformResponse updateTag(@Valid @RequestBody TagCreateRequest tagCreateRequest) {
        tagFlow.update(tagCreateRequest);
        return ResponseUtil.success();
    }

    /**
     * http://localhost:8080/platform-api/tags?domain=Driver&page=0&size=2
     * page和size参数控制分页
     */
    @ApiOperation(value = "查询标签")
    @GetMapping("/tags")
    public PlatformResponse<Page<TagQueryResponse>> getAllTags(@Valid TagQueryRequest tagQueryRequest,
                                                               @PageableDefault(value = 10, sort = {"tagId"}, direction = Sort.Direction.DESC)
                                   Pageable pageable) {

        return ResponseUtil.success(tagFlow.getAllTags(tagQueryRequest, pageable));
    }

    @ApiOperation(value = "获取标签")
    @GetMapping("/tags/{id}")
    public PlatformResponse<TagCreateRequest> getTag(@PathVariable Long id) {
        return ResponseUtil.success(tagFlow.getTag(id));
    }


}
