package com.sunyard.szyy.udp.datafetch.bean;

import com.sunyard.szyy.udp.common.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 数据采集配置查询条件
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class DataFetchConfigQuery extends PageQuery {

    /** 配置名称（模糊查询） */
    private String configName;

    /** 数据源类型 */
    private String sourceType;

    /** 状态 */
    private Integer status;
}
