package com.sunyard.szyy.udp.datadeal.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 数据加工规则实体
 */
@Data
public class DataDealRule implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 规则名称 */
    private String ruleName;

    /** 规则类型：CLEAN/TRANSFORM/AGGREGATE/FILTER */
    private String ruleType;

    /** 规则表达式（JSON格式） */
    private String ruleExpression;

    /** 输入数据源ID */
    private Long inputSourceId;

    /** 输出数据源ID */
    private Long outputSourceId;

    /** 执行优先级 */
    private Integer priority;

    /** 状态：0-禁用，1-启用 */
    private Integer status;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;

    /** 创建人 */
    private String createBy;

    /** 备注 */
    private String remark;
}
