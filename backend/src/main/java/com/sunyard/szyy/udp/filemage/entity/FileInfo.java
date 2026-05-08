package com.sunyard.szyy.udp.filemage.entity;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 文件信息实体
 */
@Data
public class FileInfo implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    private String fileName;
    private String originalName;
    private String filePath;
    private String fileType;
    private Long fileSize;
    private String fileMd5;
    private String bucket;
    private Integer downloadCount;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String createBy;
    private String remark;
}
