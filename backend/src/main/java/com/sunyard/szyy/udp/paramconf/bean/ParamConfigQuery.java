package com.sunyard.szyy.udp.paramconf.bean;

import com.sunyard.szyy.udp.common.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ParamConfigQuery extends PageQuery {
    private String paramKey;
    private String paramGroup;
    private Integer status;
}
