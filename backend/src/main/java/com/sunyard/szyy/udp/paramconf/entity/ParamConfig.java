package com.sunyard.szyy.udp.paramconf.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 系统参数配置实体
 */
@Data
public class ParamConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 参数键 */
    private String paramKey;

    /** 参数值 */
    private String paramValue;

    /** 参数类型：STRING/NUMBER/BOOLEAN/JSON */
    private String paramType;

    /** 参数分组 */
    private String paramGroup;

    /** 参数描述 */
    private String description;

    /** 是否系统参数：0-否，1-是 */
    private Integer isSystem;

    /** 状态：0-禁用，1-启用 */
    private Integer status;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;

    /** 创建人 */
    private String createBy;
}
