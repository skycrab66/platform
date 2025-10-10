package com.fbi.platform.domain.model;

import com.fbi.platform.common.enums.DataType;
import com.fbi.platform.common.enums.Domain;
import com.fbi.platform.common.enums.State;
import com.fbi.platform.common.enums.UpdateCycle;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Created by yihaibo on 2025-09-08.
 */
@Data
@Builder
public class TagDo {
    private Long tagId;
    private Domain domain;
    private String tagCode;
    private String tagName;
    private String owner;
    private Integer isMiningTag;
    private String manualInstruction;
    private String wiki;
    private State state;
    private Integer firstCategoryId;
    private Integer secondCategoryId;
    private UpdateCycle updateCycle;
    private String updateExplain;
    private DataType dataType;
    private Integer resourceId;
    private Integer operator;
    private Long hitCount;
    private List<EnumEntry> enumEntries;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class EnumEntry {
        private String name;
        private String code;
    }

    public boolean isEnumDataType() {
        return dataType == DataType.Enumeration;
    }

    public boolean enumEntriesNotEmpty() {
        return isEnumDataType() && !enumEntries.isEmpty();
    }

}
