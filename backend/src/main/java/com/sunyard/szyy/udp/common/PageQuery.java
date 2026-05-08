package com.sunyard.szyy.udp.common;

import lombok.Data;

import java.io.Serializable;

/**
 * 分页查询参数基类
 */
@Data
public class PageQuery implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 当前页码，默认第1页 */
    private Integer pageNum = 1;

    /** 每页数量，默认10条 */
    private Integer pageSize = 10;

    /** 排序字段 */
    private String orderBy;

    /** 排序方式：asc/desc */
    private String orderDirection = "desc";

    /**
     * 获取分页偏移量
     */
    public Integer getOffset() {
        return (pageNum - 1) * pageSize;
    }
}
