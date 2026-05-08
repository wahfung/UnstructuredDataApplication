package com.sunyard.szyy.udp.datadeal.bean;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;

/**
 * 数据加工规则保存/更新DTO
 */
@Data
public class DataDealRuleDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主键ID（更新时必填） */
    private Long id;

    /** 规则名称 */
    @NotBlank(message = "规则名称不能为空")
    private String ruleName;

    /** 规则类型：CLEAN/TRANSFORM/AGGREGATE/FILTER */
    @NotBlank(message = "规则类型不能为空")
    private String ruleType;

    /** 规则表达式（JSON格式） */
    private String ruleExpression;

    /** 输入数据源ID */
    private Long inputSourceId;

    /** 输出数据源ID */
    private Long outputSourceId;

    /** 执行优先级 */
    private Integer priority = 0;

    /** 状态：0-禁用，1-启用 */
    private Integer status = 1;

    /** 备注 */
    private String remark;
}
