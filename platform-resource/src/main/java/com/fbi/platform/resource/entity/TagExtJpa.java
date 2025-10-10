package com.fbi.platform.resource.entity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Created by yihaibo on 2025-09-08.
 */
public interface TagExtJpa extends JpaRepository<TagExtEntity, Long> {
    Optional<TagExtEntity> findByTagId(Long tagId);
}
