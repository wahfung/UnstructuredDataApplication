package com.sunyard.szyy.udp.dataapply.bean;

import com.sunyard.szyy.udp.common.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class DataApplicationQuery extends PageQuery {
    private String appName;
    private String appType;
    private Integer status;
}
