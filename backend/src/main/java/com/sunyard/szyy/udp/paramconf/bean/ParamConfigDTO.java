package com.sunyard.szyy.udp.paramconf.bean;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;

@Data
public class ParamConfigDTO implements Serializable {
    private Long id;
    @NotBlank(message = "参数键不能为空")
    private String paramKey;
    @NotBlank(message = "参数值不能为空")
    private String paramValue;
    private String paramType = "STRING";
    private String paramGroup;
    private String description;
    private Integer isSystem = 0;
    private Integer status = 1;
}
