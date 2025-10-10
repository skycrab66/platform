package com.fbi.platform.domain.repository;

import com.fbi.platform.common.enums.Domain;
import com.fbi.platform.common.enums.State;
import com.fbi.platform.domain.model.TagDo;
import com.fbi.platform.module.request.TagQueryRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Created by yihaibo on 2025-09-08.
 */
public interface TagRepository {

    /**
     * 创建标签，返回id
     */
    Long create(TagDo tagDo);

    Long update(TagDo tagDo);

    Optional<TagDo> findByTagId(Long tagId);

    /**
     * 判断是否tagCode已存在
     */
    boolean tagCodeExist(Domain domain, String tagCode);

    /**
     * 更新tag的使用次数
     */
    Integer updateHitCount(Long tagId, Long hitCount);

    /**
     * 统计二级分类下标签数量
     */
    Map<Integer, Long> countGroupBySecondCategoryId();

    /**
     * 查找
     */
    Page<TagDo> findAll(TagQueryRequest tagQueryRequest, Pageable pageable);

    /**
     * 状态批量生效
     */
    void changeState(List<Long> tagIds, State state);
}
