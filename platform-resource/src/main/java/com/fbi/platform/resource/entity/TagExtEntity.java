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
@Table(name = "fbi_tag_ext")
@Entity
@EntityListeners(AuditingEntityListener.class)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TagExtEntity {
    @Id
    @Column(nullable = false, name = "tag_id")
    private Long tagId;
    @Column(nullable = false, name = "enumeration")
    private String enumeration;
    @Builder.Default
    @Column(nullable = false, name = "ext1")
    private String ext1 = "";
    @Builder.Default
    @Column(nullable = false, name = "ext2")
    private String ext2 = "";
    @CreatedDate
    @Column(nullable = false, name = "create_time", updatable = false)
    private Date createTime;
    @Column(nullable = false, name = "update_time", updatable = false, insertable = false)
    private Date updateTime;
}

