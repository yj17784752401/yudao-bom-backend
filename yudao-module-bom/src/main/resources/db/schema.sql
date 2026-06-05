-- =============================================
-- 1. 设备主数据表
-- =============================================
DROP TABLE IF EXISTS `device`;
CREATE TABLE `device` (
                          `id` bigint(20) NOT NULL AUTO_INCREMENT,
                          `code` varchar(64) NOT NULL COMMENT '设备编码',
                          `name` varchar(128) NOT NULL COMMENT '设备名称',
                          `status` varchar(32) NOT NULL DEFAULT '正常' COMMENT '状态：正常/禁用',
                          `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
                          PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 初始设备数据
INSERT INTO `device` (`id`, `code`, `name`, `status`) VALUES
                                                          (1001, 'EXC-001', '挖掘机XE215D', '正常'),
                                                          (1002, 'LDR-001', '装载机ZL50CN', '正常'),
                                                          (1003, 'CRN-001', '起重机QY25K', '禁用');

-- =============================================
-- 2. 备件库存表（假设已存在，用于联表查询）
-- =============================================
DROP TABLE IF EXISTS `spare_part`;
CREATE TABLE `spare_part` (
                              `id` bigint(20) NOT NULL AUTO_INCREMENT,
                              `name` varchar(128) NOT NULL COMMENT '备件名称',
                              `inventory` int(11) NOT NULL DEFAULT 0 COMMENT '当前库存量',
                              PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO `spare_part` (`id`, `name`, `inventory`) VALUES
                                                         (5001, '空气滤清器', 12),
                                                         (5002, '通用滤清器', 5),
                                                         (5003, '液压油滤芯', 8),
                                                         (5004, '发动机机油', 20),
                                                         (5005, '斗齿', 0);

-- =============================================
-- 3. BOM主表（技术参数用JSON字段存储）
-- =============================================
DROP TABLE IF EXISTS `bom_main`;
CREATE TABLE `bom_main` (
                            `id` bigint(20) NOT NULL AUTO_INCREMENT,
                            `device_id` bigint(20) NOT NULL COMMENT '设备ID',
                            `version` varchar(16) NOT NULL COMMENT '版本号，如1.0/1.1',
                            `status` varchar(32) NOT NULL DEFAULT '草稿' COMMENT '草稿/已发布/历史',
                            `bom_category` varchar(64) DEFAULT NULL COMMENT 'BOM分类（机械/电气/软件）',
                            `base_info` text COMMENT '基础信息JSON，存储名称/描述等',
                            `tech_params_json` text COMMENT '技术参数JSON',
                            `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
                            `published_at` datetime DEFAULT NULL COMMENT '发布时间',
                            PRIMARY KEY (`id`),
                            UNIQUE KEY `uk_device_version` (`device_id`,`version`),
                            KEY `idx_device_id` (`device_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================
-- 4. 可换备件关联表
-- =============================================
DROP TABLE IF EXISTS `bom_substitute_part`;
CREATE TABLE `bom_substitute_part` (
                                       `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                       `bom_id` bigint(20) NOT NULL COMMENT 'BOM ID',
                                       `spare_part_id` bigint(20) NOT NULL COMMENT '备件ID',
                                       `priority` int(11) NOT NULL COMMENT '替代优先级（越小越高）',
                                       `substitute_type` varchar(32) DEFAULT NULL COMMENT '直接替代/兼容替代',
                                       PRIMARY KEY (`id`),
                                       KEY `idx_bom_id` (`bom_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================
-- 5. 保养/点检/巡检标准表
-- =============================================
DROP TABLE IF EXISTS `bom_maintenance_standard`;
CREATE TABLE `bom_maintenance_standard` (
                                            `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                            `bom_id` bigint(20) NOT NULL COMMENT 'BOM ID',
                                            `standard_name` varchar(128) NOT NULL,
                                            `cycle_type` varchar(32) NOT NULL COMMENT '每日/每周/每月/每季/每年',
                                            `cycle_value` int(11) NOT NULL,
                                            `executor_role` varchar(64) DEFAULT NULL,
                                            `standard_type` varchar(32) NOT NULL COMMENT '保养/点检/巡检',
                                            PRIMARY KEY (`id`),
                                            KEY `idx_bom_id` (`bom_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================
-- 6. 文档资料关联表
-- =============================================
DROP TABLE IF EXISTS `bom_document`;
CREATE TABLE `bom_document` (
                                `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                `bom_id` bigint(20) NOT NULL COMMENT 'BOM ID',
                                `document_id` bigint(20) NOT NULL COMMENT '文件服务文档ID',
                                `doc_type` varchar(32) DEFAULT NULL COMMENT '图纸/说明书/程序',
                                PRIMARY KEY (`id`),
                                KEY `idx_bom_id` (`bom_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================
-- 测试数据
-- =============================================
-- 设备1001已有BOM历史数据（用于测试版本切换）
INSERT INTO `bom_main` (`id`, `device_id`, `version`, `status`, `bom_category`, `base_info`, `tech_params_json`, `created_at`, `published_at`) VALUES
                                                                                                                                                   (9000, 1001, '1.0', '已发布', '机械', '{"name":"挖掘机主BOM V1","description":"初始版本"}', '[{"key":"整机重量","value":"21000","unit":"kg"}]', '2025-01-01 10:00:00', '2025-01-01 10:30:00'),
                                                                                                                                                   (9001, 1001, '1.1', '历史', '机械', '{"name":"挖掘机主BOM V1.1","description":"增加电气部分"}', '[{"key":"整机重量","value":"21500","unit":"kg"}]', '2025-02-01 09:00:00', '2025-02-01 09:05:00'),
                                                                                                                                                   (9002, 1001, '1.2', '草稿', '机械', '{"name":"挖掘机主BOM V1.2","description":"优化液压"}', '[{"key":"整机重量","value":"21500","unit":"kg"},{"key":"斗容","value":"1.0","unit":"m³"}]', '2025-03-01 08:00:00', NULL);

INSERT INTO `bom_substitute_part` (`bom_id`, `spare_part_id`, `priority`, `substitute_type`) VALUES
                                                                                                 (9000, 5001, 1, '直接替代'),
                                                                                                 (9000, 5002, 2, '兼容替代'),
                                                                                                 (9001, 5001, 1, '直接替代'),
                                                                                                 (9001, 5003, 1, '直接替代');

INSERT INTO `bom_maintenance_standard` (`bom_id`, `standard_name`, `cycle_type`, `cycle_value`, `executor_role`, `standard_type`) VALUES
                                                                                                                                      (9000, '发动机机油检查', '每日', 1, '操作工', '点检'),
                                                                                                                                      (9000, '更换液压油', '月', 6, '维修工', '保养'),
                                                                                                                                      (9001, '齿轮箱润滑', '周', 1, '维修工', '保养'),
                                                                                                                                      (9002, '斗杆焊缝检查', '月', 1, '工程师', '巡检');


INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `status`, `visible`, `keep_alive`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
                                                                                                                                                                                                                       (20001, 'BOM管理', '', 1, 999, 0, '/bom', 'ep:notebook', '', 0, 1, 1, '1', NOW(), '1', NOW(), 0),
                                                                                                                                                                                                                       (20002, 'BOM版本管理', '', 2, 1, 20001, 'version', 'ep:list', 'bom/version/index', 0, 1, 1, '1', NOW(), '1', NOW(), 0);