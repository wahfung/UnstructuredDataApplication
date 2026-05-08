package com.sunyard.szyy.udp.filemage.bean;

import lombok.Data;
import java.io.Serializable;

@Data
public class FileUploadDTO implements Serializable {
    private String bucket;
    private String remark;
}
