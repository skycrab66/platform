package com.fbi.platform.resource.entity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

/**
 * Created by yihaibo on 2025-09-08.
 */
public interface TagJpa extends JpaRepository<TagEntity, Long>, JpaSpecificationExecutor<TagEntity> {
    @Query(value = "select secondCategoryId, count(*) as cnt from TagEntity group by secondCategoryId")
    List<?> findGroupBySecondCategoryId();

    Optional<TagEntity> findByTagId(Long tagId);

    Optional<TagEntity> findByDomainAndTagCode(Integer domain, String tagCode);

    @Modifying
    @Query(value = "update TagEntity set hitCount = :hitCount where tagId = :tagId")
    Integer updateHitCount(@Param("tagId") Long tagId, @Param("hitCount") Long hitCount);

    @Modifying
    @Query("update TagEntity set state = :state where tagId in :tagIds")
    void changeState(@Param(value = "tagIds") List<Long> tagIds, @Param(value = "state") Integer state);

    boolean existsByDomainAndFirstCategoryId(Integer domain, Integer firstCategoryId);

    boolean existsByDomainAndFirstCategoryIdAndSecondCategoryId(Integer domain, Integer firstCategoryId, Integer secondCategoryId);
}
