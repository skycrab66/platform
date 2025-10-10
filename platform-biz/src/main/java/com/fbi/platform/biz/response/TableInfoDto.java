package com.fbi.platform.biz.response;

import lombok.Data;

import java.util.List;

/**
 * Created by yihaibo on 2025/9/08.
 */
@Data
public class TableInfoDto {
    private TableInfo info;

    @Data
    public static class TableInfo {
        private Table table;
        private List<Column> columns;
    }

    @Data
    public static class Table {
        private String creator;

        private String name;

        private String nameCn;

        private String partitionColumn;

        private String description;

        private String location;

        private String categoryName;

        private String db;

        private String levelTypeName;

        private Integer isEffective;
    }

    @Data
    public static class Column {
        private String name;

        private String comment;

        private String type;
    }
}
