package com.sunyard.szyy.udp.dataapply.entity;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 数据应用实体
 */
@Data
public class DataApplication implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    private String appName;
    private String appCode;
    private String appType;
    private String dataSource;
    private String queryConfig;
    private String displayConfig;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String createBy;
    private String remark;
}
