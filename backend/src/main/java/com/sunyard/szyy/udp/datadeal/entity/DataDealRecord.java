package com.sunyard.szyy.udp.datadeal.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 数据加工任务执行记录实体
 */
@Data
public class DataDealRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 规则ID */
    private Long ruleId;

    /** 执行开始时间 */
    private LocalDateTime startTime;

    /** 执行结束时间 */
    private LocalDateTime endTime;

    /** 执行状态：0-失败，1-成功，2-执行中 */
    private Integer status;

    /** 输入数据量 */
    private Long inputCount;

    /** 输出数据量 */
    private Long outputCount;

    /** 错误信息 */
    private String errorMsg;

    /** 创建时间 */
    private LocalDateTime createTime;
}
