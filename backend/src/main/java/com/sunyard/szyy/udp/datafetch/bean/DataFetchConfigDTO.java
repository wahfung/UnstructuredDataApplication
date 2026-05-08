package com.sunyard.szyy.udp.datafetch.bean;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;

/**
 * 数据采集配置保存/更新DTO
 */
@Data
public class DataFetchConfigDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主键ID（更新时必填） */
    private Long id;

    /** 配置名称 */
    @NotBlank(message = "配置名称不能为空")
    private String configName;

    /** 数据源类型：DATABASE/FILE/API/FTP */
    @NotBlank(message = "数据源类型不能为空")
    private String sourceType;

    /** 数据源地址 */
    @NotBlank(message = "数据源地址不能为空")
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
    private Integer status = 1;

    /** 备注 */
    private String remark;
}
