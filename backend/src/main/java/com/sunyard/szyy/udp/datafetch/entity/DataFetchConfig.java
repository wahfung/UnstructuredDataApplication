package com.sunyard.szyy.udp.datafetch.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 数据采集配置实体
 */
@Data
public class DataFetchConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 配置名称 */
    private String configName;

    /** 数据源类型：DATABASE/FILE/API/FTP */
    private String sourceType;

    /** 数据源地址 */
    private String sourceUrl;

    /** 数据源用户名 */
    private String sourceUsername;

    /** 数据源密码 */
    private String sourcePassword;

    /** 采集规则（JSON格式） */
    private String fetchRule;

    /** 采集频率（CRON表达式） */
    private String fetchCron;

    /** 状态：0-禁用，1-启用 */
    private Integer status;

    /** 最后采集时间 */
    private LocalDateTime lastFetchTime;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;

    /** 创建人 */
    private String createBy;

    /** 备注 */
    private String remark;
}
