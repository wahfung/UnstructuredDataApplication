package com.sunyard.szyy.udp.dataapply.bean;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.io.Serializable;

@Data
public class DataApplicationDTO implements Serializable {
    private Long id;
    @NotBlank(message = "应用名称不能为空")
    private String appName;
    @NotBlank(message = "应用编码不能为空")
    private String appCode;
    private String appType;
    private String dataSource;
    private String queryConfig;
    private String displayConfig;
    private Integer status = 1;
    private String remark;
}
