-- ============================================
-- 非结构化数据应用平台 数据库初始化脚本
-- MySQL 8.0.25
-- 编码: UTF-8
-- ============================================

-- 设置字符集确保中文正确显示
SET NAMES utf8mb4;
SET CHARACTER SET utf8mb4;
SET character_set_connection=utf8mb4;

-- 创建数据库
CREATE DATABASE IF NOT EXISTS udp_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE udp_db;

-- ============================================
-- 数据采集模块
-- ============================================

-- 数据采集配置表
DROP TABLE IF EXISTS t_data_fetch_config;
CREATE TABLE t_data_fetch_config (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    config_name VARCHAR(100) NOT NULL COMMENT '配置名称',
    source_type VARCHAR(50) NOT NULL COMMENT '数据源类型：DATABASE/FILE/API/FTP',
    source_url VARCHAR(500) NOT NULL COMMENT '数据源地址',
    source_username VARCHAR(100) COMMENT '数据源用户名',
    source_password VARCHAR(200) COMMENT '数据源密码',
    fetch_rule TEXT COMMENT '采集规则（JSON格式）',
    fetch_cron VARCHAR(50) COMMENT '采集频率（CRON表达式）',
    status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    last_fetch_time DATETIME COMMENT '最后采集时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    remark VARCHAR(500) COMMENT '备注',
    INDEX idx_source_type (source_type),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='数据采集配置表';

-- 数据采集记录表
DROP TABLE IF EXISTS t_data_fetch_record;
CREATE TABLE t_data_fetch_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    config_id BIGINT NOT NULL COMMENT '配置ID',
    start_time DATETIME COMMENT '采集开始时间',
    end_time DATETIME COMMENT '采集结束时间',
    status TINYINT DEFAULT 2 COMMENT '采集状态：0-失败，1-成功，2-进行中',
    data_count BIGINT DEFAULT 0 COMMENT '采集数据量',
    file_size BIGINT DEFAULT 0 COMMENT '文件大小(字节)',
    storage_path VARCHAR(500) COMMENT '存储路径',
    error_msg TEXT COMMENT '错误信息',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_config_id (config_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='数据采集记录表';

-- ============================================
-- 数据加工模块
-- ============================================

-- 数据加工规则表
DROP TABLE IF EXISTS t_data_deal_rule;
CREATE TABLE t_data_deal_rule (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    rule_name VARCHAR(100) NOT NULL COMMENT '规则名称',
    rule_type VARCHAR(50) NOT NULL COMMENT '规则类型：CLEAN/TRANSFORM/AGGREGATE/FILTER',
    rule_expression TEXT COMMENT '规则表达式（JSON格式）',
    input_source_id BIGINT COMMENT '输入数据源ID',
    output_source_id BIGINT COMMENT '输出数据源ID',
    priority INT DEFAULT 0 COMMENT '执行优先级',
    status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    remark VARCHAR(500) COMMENT '备注',
    INDEX idx_rule_type (rule_type),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='数据加工规则表';

-- 数据加工记录表
DROP TABLE IF EXISTS t_data_deal_record;
CREATE TABLE t_data_deal_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    rule_id BIGINT NOT NULL COMMENT '规则ID',
    start_time DATETIME COMMENT '执行开始时间',
    end_time DATETIME COMMENT '执行结束时间',
    status TINYINT DEFAULT 2 COMMENT '执行状态：0-失败，1-成功，2-执行中',
    input_count BIGINT DEFAULT 0 COMMENT '输入数据量',
    output_count BIGINT DEFAULT 0 COMMENT '输出数据量',
    error_msg TEXT COMMENT '错误信息',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_rule_id (rule_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='数据加工记录表';

-- ============================================
-- 参数配置模块
-- ============================================

-- 系统参数配置表
DROP TABLE IF EXISTS t_param_config;
CREATE TABLE t_param_config (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    param_key VARCHAR(100) NOT NULL UNIQUE COMMENT '参数键',
    param_value TEXT COMMENT '参数值',
    param_type VARCHAR(20) DEFAULT 'STRING' COMMENT '参数类型：STRING/NUMBER/BOOLEAN/JSON',
    param_group VARCHAR(50) COMMENT '参数分组',
    description VARCHAR(500) COMMENT '参数描述',
    is_system TINYINT DEFAULT 0 COMMENT '是否系统参数：0-否，1-是',
    status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    INDEX idx_param_group (param_group),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统参数配置表';

-- ============================================
-- 文件管理模块
-- ============================================

-- 文件信息表
DROP TABLE IF EXISTS t_file_info;
CREATE TABLE t_file_info (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    file_name VARCHAR(200) NOT NULL COMMENT '文件名',
    original_name VARCHAR(200) COMMENT '原始文件名',
    file_path VARCHAR(500) NOT NULL COMMENT '文件路径',
    file_type VARCHAR(50) COMMENT '文件类型',
    file_size BIGINT DEFAULT 0 COMMENT '文件大小(字节)',
    file_md5 VARCHAR(64) COMMENT '文件MD5',
    bucket VARCHAR(100) DEFAULT 'default' COMMENT '存储桶',
    download_count INT DEFAULT 0 COMMENT '下载次数',
    status TINYINT DEFAULT 1 COMMENT '状态：0-删除，1-正常',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    remark VARCHAR(500) COMMENT '备注',
    INDEX idx_file_type (file_type),
    INDEX idx_bucket (bucket),
    INDEX idx_file_md5 (file_md5)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='文件信息表';

-- ============================================
-- 数据应用模块
-- ============================================

-- 数据应用表
DROP TABLE IF EXISTS t_data_application;
CREATE TABLE t_data_application (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    app_name VARCHAR(100) NOT NULL COMMENT '应用名称',
    app_code VARCHAR(50) NOT NULL UNIQUE COMMENT '应用编码',
    app_type VARCHAR(50) COMMENT '应用类型',
    data_source VARCHAR(500) COMMENT '数据源',
    query_config TEXT COMMENT '查询配置',
    display_config TEXT COMMENT '展示配置',
    status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    remark VARCHAR(500) COMMENT '备注',
    INDEX idx_app_type (app_type),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='数据应用表';

-- ============================================
-- 系统用户表
-- ============================================

DROP TABLE IF EXISTS t_sys_user;
CREATE TABLE t_sys_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(200) NOT NULL COMMENT '密码',
    real_name VARCHAR(50) COMMENT '真实姓名',
    email VARCHAR(100) COMMENT '邮箱',
    phone VARCHAR(20) COMMENT '手机号',
    avatar VARCHAR(200) COMMENT '头像',
    status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    last_login_time DATETIME COMMENT '最后登录时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统用户表';

-- ============================================
-- 初始化演示数据
-- ============================================

-- 插入管理员用户 (密码: admin123 使用BCrypt加密)
INSERT INTO t_sys_user (username, password, real_name, email, phone, status) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iZdcLHzyQzL7fcnhRp4OdPqGxFMa', '系统管理员', 'admin@sunyard.com', '13800138000', 1),
('user01', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iZdcLHzyQzL7fcnhRp4OdPqGxFMa', '测试用户', 'user01@sunyard.com', '13800138001', 1);

-- 插入数据采集配置示例
INSERT INTO t_data_fetch_config (config_name, source_type, source_url, source_username, source_password, fetch_rule, fetch_cron, status, create_by, remark) VALUES
('MySQL业务数据采集', 'DATABASE', 'jdbc:mysql://localhost:3306/business_db', 'root', 'root123456', '{"tables": ["orders", "customers"], "mode": "incremental"}', '0 0 2 * * ?', 1, 'admin', '每日凌晨2点增量采集业务数据'),
('FTP文件采集', 'FTP', 'ftp://192.168.1.100:21/data', 'ftpuser', 'ftppass', '{"pattern": "*.csv", "recursive": true}', '0 0 * * * ?', 1, 'admin', '每小时采集FTP服务器CSV文件'),
('REST API数据采集', 'API', 'https://api.example.com/v1/data', 'apikey123', '', '{"method": "GET", "headers": {"Authorization": "Bearer token"}}', '0 */30 * * * ?', 1, 'admin', '每30分钟调用外部API获取数据');

-- 插入数据加工规则示例
INSERT INTO t_data_deal_rule (rule_name, rule_type, rule_expression, priority, status, create_by, remark) VALUES
('数据清洗-去重', 'CLEAN', '{"operation": "deduplicate", "keys": ["id", "create_time"]}', 10, 1, 'admin', '根据ID和创建时间去除重复数据'),
('数据转换-日期格式', 'TRANSFORM', '{"operation": "transform", "field": "date", "from": "yyyy/MM/dd", "to": "yyyy-MM-dd"}', 20, 1, 'admin', '将日期格式统一转换'),
('数据过滤-状态筛选', 'FILTER', '{"operation": "filter", "condition": "status = 1"}', 5, 1, 'admin', '过滤出有效状态的数据'),
('数据聚合-统计汇总', 'AGGREGATE', '{"operation": "aggregate", "groupBy": ["category"], "sum": ["amount"]}', 30, 1, 'admin', '按分类汇总金额');

-- 插入系统参数配置示例
INSERT INTO t_param_config (param_key, param_value, param_type, param_group, description, is_system, status, create_by) VALUES
('system.name', '非结构化数据应用平台', 'STRING', 'system', '系统名称', 1, 1, 'admin'),
('system.version', '1.0.0', 'STRING', 'system', '系统版本', 1, 1, 'admin'),
('upload.max.size', '104857600', 'NUMBER', 'upload', '上传文件最大大小(字节)', 0, 1, 'admin'),
('upload.allowed.types', 'pdf,doc,docx,xls,xlsx,csv,txt,jpg,png', 'STRING', 'upload', '允许上传的文件类型', 0, 1, 'admin'),
('fetch.retry.times', '3', 'NUMBER', 'fetch', '采集失败重试次数', 0, 1, 'admin'),
('fetch.timeout', '30000', 'NUMBER', 'fetch', '采集超时时间(毫秒)', 0, 1, 'admin');

-- 插入文件信息示例
INSERT INTO t_file_info (file_name, original_name, file_path, file_type, file_size, file_md5, bucket, download_count, status, create_by, remark) VALUES
('20240101_report.pdf', '年度报告.pdf', 'default/2024/01/01/20240101_report.pdf', 'pdf', 2048576, 'abc123def456', 'default', 15, 1, 'admin', '2024年度报告文档'),
('data_20240115.csv', '业务数据导出.csv', 'default/2024/01/15/data_20240115.csv', 'csv', 512000, 'def789ghi012', 'default', 8, 1, 'admin', '业务数据导出文件'),
('image_001.png', '流程图.png', 'images/2024/01/20/image_001.png', 'png', 102400, 'ghi345jkl678', 'images', 25, 1, 'admin', '系统流程图');

-- 插入数据应用示例
INSERT INTO t_data_application (app_name, app_code, app_type, data_source, query_config, display_config, status, create_by, remark) VALUES
('销售数据报表', 'SALES_REPORT', 'REPORT', 'sales_db', '{"sql": "SELECT * FROM sales WHERE date >= ?", "params": ["startDate"]}', '{"type": "table", "columns": ["date", "product", "amount"]}', 1, 'admin', '销售数据统计报表'),
('客户分析看板', 'CUSTOMER_DASHBOARD', 'DASHBOARD', 'crm_db', '{"sql": "SELECT region, COUNT(*) as cnt FROM customers GROUP BY region"}', '{"type": "chart", "chartType": "pie"}', 1, 'admin', '客户区域分布看板'),
('数据导出服务', 'DATA_EXPORT', 'API', 'warehouse_db', '{"sql": "SELECT * FROM warehouse_data", "format": "csv"}', '{"type": "download"}', 1, 'admin', '数据仓库数据导出接口');

-- ============================================
-- 初始化完成
-- ============================================
SELECT '数据库初始化完成!' AS message;
