package com.fbi.platform.resource.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.util.Date;

/**
 * 标签
 * Created by yihaibo on 2025-09-08.
 */
@Table(name = "fbi_tag")
@Entity
@EntityListeners(AuditingEntityListener.class)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TagEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, name = "tag_id")
    private Long tagId;
    @Column(nullable = false, name = "domain")
    private Integer domain;
    @Column(nullable = false, name = "tag_code")
    private String tagCode;
    @Column(nullable = false, name = "tag_name")
    private String tagName;
    @Column(nullable = false, name = "owner")
    private String owner;
    @Column(nullable = false, name = "is_mining_tag")
    private Integer isMiningTag;
    @Column(nullable = false, name = "manual_instruction")
    private String manualInstruction;
    @Column(nullable = false, name = "wiki")
    private String wiki;
    @Column(nullable = false, name = "state")
    private Integer state;
    @Column(nullable = false, name = "update_cycle")
    private Integer updateCycle;
    @Column(nullable = false, name = "update_explain")
    private String updateExplain;
    @Column(nullable = false, name = "data_type")
    private Integer dataType;
    @Column(nullable = false, name = "resource_id")
    private Integer resourceId;
    @Column(nullable = false, name = "first_category_id")
    private Integer firstCategoryId;
    @Column(nullable = false, name = "second_category_id")
    private Integer secondCategoryId;
    @Column(nullable = false, name = "operator")
    private Integer operator;
    @Column(nullable = false, name = "hit_count", updatable = false)
    private Long hitCount;
    @CreatedDate
    @Column(nullable = false, name = "create_time", updatable = false)
    private Date createTime;
    @Column(nullable = false, name = "update_time", updatable = false, insertable = false)
    private Date updateTime;
}

