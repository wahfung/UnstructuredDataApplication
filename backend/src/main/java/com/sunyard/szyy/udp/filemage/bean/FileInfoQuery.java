package com.sunyard.szyy.udp.filemage.bean;

import com.sunyard.szyy.udp.common.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class FileInfoQuery extends PageQuery {
    private String fileName;
    private String fileType;
    private String bucket;
    private Integer status;
}
