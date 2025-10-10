package com.fbi.platform.resource.dao;

import com.github.wenhao.jpa.Specifications;
import com.google.common.collect.Lists;
import com.fbi.platform.common.enums.DataType;
import com.fbi.platform.common.enums.Domain;
import com.fbi.platform.common.enums.State;
import com.fbi.platform.common.enums.UpdateCycle;
import com.fbi.platform.common.log.Logging;
import com.fbi.platform.common.utils.JsonUtil;
import com.fbi.platform.domain.model.TagDo;
import com.fbi.platform.domain.repository.TagRepository;
import com.fbi.platform.module.request.TagQueryRequest;
import com.fbi.platform.resource.entity.TagEntity;
import com.fbi.platform.resource.entity.TagExtEntity;
import com.fbi.platform.resource.entity.TagExtJpa;
import com.fbi.platform.resource.entity.TagJpa;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Created by yihaibo on 2025/09/08.
 */
@Logging
@Repository
@Slf4j
public class TagDao implements TagRepository {

    @Resource
    private TagJpa tagJpa;

    @Resource
    private TagExtJpa tagExtJpa;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long create(TagDo tagDo) {
        TagEntity tagEntity = buildCommon(tagDo)
                .hitCount(0L)
                .build();
        tagJpa.save(tagEntity);

        Long tagId = tagEntity.getTagId();
        tagDo.setTagId(tagId);
        updateEnumEntries(tagDo);

        return tagId;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long update(TagDo tagDo) {
        TagEntity tagEntity = buildCommon(tagDo)
                .tagId(tagDo.getTagId())
                .build();
        tagJpa.save(tagEntity);
        updateEnumEntries(tagDo);

        return tagEntity.getTagId();
    }

    private void updateEnumEntries(TagDo tagDo) {
        if(tagDo.enumEntriesNotEmpty()) {
            TagExtEntity tagExtEntity = TagExtEntity.builder()
                    .tagId(tagDo.getTagId())
                    .enumeration(JsonUtil.toJson(tagDo.getEnumEntries()))
                    .build();
            tagExtJpa.save(tagExtEntity);
        }
    }

    private TagEntity.TagEntityBuilder buildCommon(TagDo tagDo) {
        val t = tagDo;
        return TagEntity.builder()
                .domain(t.getDomain().getId())
                .tagCode(t.getTagCode())
                .tagName(t.getTagName())
                .owner(t.getOwner())
                .isMiningTag(t.getIsMiningTag())
                .manualInstruction(t.getManualInstruction())
                .wiki(t.getWiki())
                .state(t.getState().getId())
                .updateCycle(t.getUpdateCycle().getId())
                .updateExplain(t.getUpdateExplain())
                .dataType(t.getDataType().getId())
                .resourceId(t.getResourceId())
                .firstCategoryId(t.getFirstCategoryId())
                .secondCategoryId(t.getSecondCategoryId())
                .operator(t.getOperator());
    }

    @Override
    public Optional<TagDo> findByTagId(Long tagId) {
        Optional<TagEntity> optional = tagJpa.findByTagId(tagId);
        if(!optional.isPresent()) {
            return Optional.empty();
        }
        TagEntity tagEntity = optional.get();
        TagDo tagDo = buildCommon(tagEntity).build();

        if(tagDo.isEnumDataType()) {
            Optional<TagExtEntity> t = tagExtJpa.findByTagId(tagId);
            if(t.isPresent()) {
                TagExtEntity tagExtEntity = t.get();
                List<TagDo.EnumEntry> enumEntries = JsonUtil.fromJsonList(tagExtEntity.getEnumeration(), TagDo.EnumEntry.class);
                tagDo.setEnumEntries(enumEntries);
            }else {
                tagDo.setEnumEntries(Lists.newArrayList());
            }
        }

        return Optional.of(tagDo);
    }


    private TagDo.TagDoBuilder buildCommon(TagEntity tagEntity) {
        val e = tagEntity;
        return TagDo.builder()
                .tagId(e.getTagId())
                .domain(Domain.valueOf(e.getDomain()))
                .tagCode(e.getTagCode())
                .tagName(e.getTagName())
                .owner(e.getOwner())
                .isMiningTag(e.getIsMiningTag())
                .manualInstruction(e.getManualInstruction())
                .wiki(e.getWiki())
                .state(State.valueOf(e.getState()))
                .firstCategoryId(e.getFirstCategoryId())
                .secondCategoryId(e.getSecondCategoryId())
                .updateCycle(UpdateCycle.valueOf(e.getUpdateCycle()))
                .updateExplain(e.getUpdateExplain())
                .dataType(DataType.valueOf(e.getDataType()))
                .resourceId(e.getResourceId())
                .hitCount(e.getHitCount())
                .operator(e.getOperator());
    }

    @Override
    public boolean tagCodeExist(Domain domain, String tagCode) {
        return tagJpa.findByDomainAndTagCode(domain.getId(), tagCode)
                .isPresent();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Integer updateHitCount(Long tagId, Long hitCount) {
        return tagJpa.updateHitCount(tagId, hitCount);
    }

    /**
     * 统计二级分类下标签数量
     */
    @Override
    public Map<Integer, Long> countGroupBySecondCategoryId() {
        return tagJpa.findGroupBySecondCategoryId()
                .stream()
                .map(row -> {
                    Object[] cells = (Object[]) row;
                    Integer secondCategoryId = (Integer)cells[0];
                    Long count = (Long)cells[1];
                    return Pair.of(secondCategoryId, count);
                })
                .collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    }

    /**
     * 特征量可控
     * todo es
     */
    @Override
    public Page<TagDo> findAll(TagQueryRequest tagQueryRequest, Pageable pageable) {
        val q = tagQueryRequest;
        Specification<TagEntity> specification = Specifications.<TagEntity>and()
                .eq("domain", tagQueryRequest.getDomain().getId())
                .eq(Objects.nonNull(q.getFirstCategoryId()), "firstCategoryId", q.getFirstCategoryId())
                .eq(Objects.nonNull(q.getSecondCategoryId()), "secondCategoryId", q.getSecondCategoryId())
                .eq(Objects.nonNull(q.getState()), "state", Optional.ofNullable(q.getState()).map(State::getId).orElse(0))
                .like(StringUtils.isNotBlank(q.getTagCode()), "tagCode", "%" + q.getTagCode() + "%")
                .like(StringUtils.isNotBlank(q.getTagName()), "tagName", "%" + q.getTagName() + "%")
                .build();
        Page<TagEntity> data = tagJpa.findAll(specification, pageable);
        List<TagDo> tagDos = data.getContent().stream().map(e -> buildCommon(e).build()).collect(Collectors.toList());
        Page<TagDo> result = new PageImpl<>(tagDos, pageable, data.getTotalElements());
        return result;
    }

    /**
     * 状态批量生效
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void changeState(List<Long> tagIds, State state) {
        tagJpa.changeState(tagIds, state.getId());
    }
}

