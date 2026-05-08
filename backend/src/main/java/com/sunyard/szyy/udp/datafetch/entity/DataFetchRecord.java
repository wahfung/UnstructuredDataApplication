package com.sunyard.szyy.udp.datafetch.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 数据采集记录实体
 */
@Data
public class DataFetchRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 配置ID */
    private Long configId;

    /** 采集开始时间 */
    private LocalDateTime startTime;

    /** 采集结束时间 */
    private LocalDateTime endTime;

    /** 采集状态：0-失败，1-成功，2-进行中 */
    private Integer status;

    /** 采集数据量 */
    private Long dataCount;

    /** 文件大小(字节) */
    private Long fileSize;

    /** 存储路径 */
    private String storagePath;

    /** 错误信息 */
    private String errorMsg;

    /** 创建时间 */
    private LocalDateTime createTime;
}
