package com.fbi.platform.biz.flow;

import com.fbi.platform.common.enums.DataType;
import com.fbi.platform.common.enums.State;
import com.fbi.platform.common.enums.StatusCode;
import com.fbi.platform.common.log.Logging;
import com.fbi.platform.common.exception.ExceptionUtil;
import com.fbi.platform.domain.model.TagDo;
import com.fbi.platform.domain.repository.TagRepository;
import com.fbi.platform.module.request.TagCreateRequest;
import com.fbi.platform.module.request.TagQueryRequest;
import com.fbi.platform.module.response.TagQueryResponse;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Created by yihaibo on 2025/9/08.
 */
@Component
@Logging
@Slf4j
public class TagFlow {

    @Resource
    private TagRepository tagRepository;

    public TagDo create(TagCreateRequest req) {
        checkParameters(req);
        checkTagCodeExist(req);

        TagDo tagDo = buildCommon(req).build();
        Long tagId = tagRepository.create(tagDo);
        tagDo.setTagId(tagId);
        return tagDo;
    }

    public TagDo update(TagCreateRequest req) {
        if(Objects.isNull(req.getTagId())) {
            ExceptionUtil.doThrow(StatusCode.PARAM_IS_EMPTY, "tagId");
        }
        checkParameters(req);
        TagDo tagDo = buildCommon(req)
                .tagId(req.getTagId())
                .build();
        Long tagId = tagRepository.update(tagDo);
        tagDo.setTagId(tagId);
        return tagDo;
    }

    private void checkParameters(TagCreateRequest req) {
        if(req.getDataType() == DataType.Resouce && Objects.isNull(req.getResourceId())) {
            ExceptionUtil.doThrow(StatusCode.PARAM_IS_EMPTY, "resourceId");
        }
    }

    private void checkTagCodeExist(TagCreateRequest req) {
        if(tagRepository.tagCodeExist(req.getDomain(), req.getTagCode())) {
            ExceptionUtil.doThrow(StatusCode.DATA_ALREADY_EXIST, req.getTagCode());
        }
    }

    private TagDo.TagDoBuilder buildCommon(TagCreateRequest req) {
        Integer resourceId = req.getDataType() == DataType.Resouce ? req.getResourceId() : 0;

        TagDo.TagDoBuilder builder = TagDo.builder()
                .domain(req.getDomain())
                .tagCode(req.getTagCode())
                .tagName(req.getTagName())
                .owner(req.getOwner())
                .isMiningTag(req.getIsMiningTag())
                .manualInstruction(req.getManualInstruction())
                .wiki(req.getWiki())
                .state(req.getState())
                .firstCategoryId(req.getFirstCategoryId())
                .secondCategoryId(req.getSecondCategoryId())
                .updateCycle(req.getUpdateCycle())
                .updateExplain(req.getUpdateExplain())
                .dataType(req.getDataType())
                .operator(req.getOperator())
                .resourceId(resourceId);

        if(Objects.nonNull(req.getEnumEntries())) {
            builder.enumEntries(req.getEnumEntries().stream()
                    .map(e -> TagDo.EnumEntry.builder()
                            .code(e.getCode())
                            .name(e.getName())
                            .build())
                    .collect(Collectors.toList())
            );
        }

        return builder;
    }

    public TagCreateRequest getTag(Long tagId) {
        Optional<TagDo> optional = tagRepository.findByTagId(tagId);
        return optional.map(this::convert)
                .orElseThrow(ExceptionUtil.elseThrow(StatusCode.DATA_NOT_EXIST, tagId));
    }

    private TagCreateRequest convert(TagDo tagDo) {
        val t = tagDo;

        List<TagCreateRequest.EnumEntry> enumEntries = null;
        if(t.isEnumDataType()) {
            enumEntries = t.getEnumEntries()
                    .stream()
                    .map(e -> TagCreateRequest.EnumEntry.builder().code(e.getCode()).name(e.getName()).build())
                    .collect(Collectors.toList());
        }
        return TagCreateRequest.builder()
                .tagId(t.getTagId())
                .domain(t.getDomain())
                .tagCode(t.getTagCode())
                .tagName(t.getTagName())
                .owner(t.getOwner())
                .isMiningTag(t.getIsMiningTag())
                .manualInstruction(t.getManualInstruction())
                .wiki(t.getWiki())
                .state(t.getState())
                .firstCategoryId(t.getFirstCategoryId())
                .secondCategoryId(t.getSecondCategoryId())
                .updateCycle(t.getUpdateCycle())
                .updateExplain(t.getUpdateExplain())
                .dataType(t.getDataType())
                .resourceId(t.getResourceId())
                .operator(t.getOperator())
                .enumEntries(enumEntries)
                .build();
    }

    public Page<TagQueryResponse> getAllTags(TagQueryRequest tagQueryRequest, Pageable pageable) {

        Page<TagDo> page = tagRepository.findAll(tagQueryRequest, pageable);

        List<TagQueryResponse> responses = page.getContent().stream().map(this::convert2Query).collect(Collectors.toList());

        Page<TagQueryResponse> result = new PageImpl<>(responses, pageable, page.getTotalElements());

        return result;
    }


    private TagQueryResponse convert2Query(TagDo tagDo) {
        val t = tagDo;
        return TagQueryResponse.builder()
                .tagId(t.getTagId())
                .domain(t.getDomain())
                .tagCode(t.getTagCode())
                .tagName(t.getTagName())
                .state(t.getState())
                .totalUseCount(t.getHitCount())
                .isMiningTag(t.getIsMiningTag())
                .manualInstruction(t.getManualInstruction())
                .wiki(t.getWiki())
                .updateCycle(t.getUpdateCycle())
                .updateExplain(t.getUpdateExplain())
                .dataType(t.getDataType())
                .resourceId(t.getResourceId())
                .operator(t.getOperator())
                .build();
    }

    public void enableState(List<Long> tagIds) {
        tagRepository.changeState(tagIds, State.Enable);
    }
}
