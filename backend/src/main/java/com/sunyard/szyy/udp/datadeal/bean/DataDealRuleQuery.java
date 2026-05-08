package com.sunyard.szyy.udp.datadeal.bean;

import com.sunyard.szyy.udp.common.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 数据加工规则查询条件
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class DataDealRuleQuery extends PageQuery {

    /** 规则名称（模糊查询） */
    private String ruleName;

    /** 规则类型 */
    private String ruleType;

    /** 状态 */
    private Integer status;
}
