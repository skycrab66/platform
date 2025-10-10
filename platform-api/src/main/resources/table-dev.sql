CREATE TABLE `fbi_tag` (
  `tag_id` bigint(20) unsigned NOT NULL AUTO_INCREMENT COMMENT '标签id',
  `domain` int(11) NOT NULL DEFAULT '0' COMMENT '标签域id, 1司机标签 2乘客标签 3实时特征',
  `tag_code` varchar(256) NOT NULL DEFAULT '' COMMENT '标签code,domain下code全局唯一,只在对应系统唯一',
  `tag_name` varchar(256) NOT NULL DEFAULT '' COMMENT '标签名称',
  `owner` varchar(128) NOT NULL DEFAULT '' COMMENT '标签负责人',
  `is_mining_tag` int(11) NOT NULL DEFAULT '0' COMMENT '是否为算法输出,0：否，1：是',
  `wiki` varchar(256) NOT NULL DEFAULT '' COMMENT '关联wiki地址',
  `state` int(11) NOT NULL DEFAULT '1' COMMENT '标签状态,1：编辑中，2：生效中',
  `first_category_id` int(11) NOT NULL DEFAULT '0' COMMENT '标签标签一级分类id',
  `second_category_id` int(11) NOT NULL DEFAULT '0' COMMENT '标签标签二级分类id',
  `manual_instruction` varchar(512) NOT NULL DEFAULT '' COMMENT '字段解释',
  `update_cycle` int(11) NOT NULL DEFAULT '0' COMMENT '更新频率,1T+0,1T+1',
  `update_explain` varchar(256) NOT NULL DEFAULT '' COMMENT '更新解释',
  `data_type` int(11) NOT NULL DEFAULT '0' COMMENT '数据类型,1数字 2日期 3是否 4文本 5枚举 6资源',
  `resource_id` int(11) NOT NULL DEFAULT '0' COMMENT '资源类型对应的资源id',
  `operator` int(11) NOT NULL DEFAULT '0' COMMENT '支持操作类型，1为等于和不等于 2为常见6种运算',
  `hit_count` bigint(20) NOT NULL DEFAULT '0' COMMENT '使用次数',
  `create_time` datetime NOT NULL DEFAULT '1970-01-01 00:00:00' COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`tag_id`),
  KEY `idx_domain_first_category_id_second_category_id` (`domain`,`first_category_id`,`second_category_id`),
  UNIQUE uniq_domain_tag_code(domain, tag_code(191))
) ENGINE=InnoDB  DEFAULT CHARSET=utf8mb4 COMMENT='标签明细';


CREATE TABLE `fbi_tag_ext` (
  `tag_id` bigint(20) unsigned NOT NULL AUTO_INCREMENT COMMENT '标签id',
  `enumeration` mediumtext  COMMENT '枚举json串',
  `ext1` varchar(256) NOT NULL DEFAULT '' COMMENT 'ext1',
  `ext2` varchar(256) NOT NULL DEFAULT '' COMMENT 'ext2',
  `create_time` datetime NOT NULL DEFAULT '1970-01-01 00:00:00' COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`tag_id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8mb4 COMMENT='标签扩展信息';