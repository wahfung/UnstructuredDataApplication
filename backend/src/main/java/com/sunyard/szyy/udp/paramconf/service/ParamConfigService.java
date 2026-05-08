package com.sunyard.szyy.udp.paramconf.service;

import com.sunyard.szyy.udp.common.PageResult;
import com.sunyard.szyy.udp.paramconf.bean.ParamConfigDTO;
import com.sunyard.szyy.udp.paramconf.bean.ParamConfigQuery;
import com.sunyard.szyy.udp.paramconf.entity.ParamConfig;

import java.util.List;

public interface ParamConfigService {
    ParamConfig getById(Long id);
    ParamConfig getByKey(String key);
    PageResult<ParamConfig> page(ParamConfigQuery query);
    List<ParamConfig> list(ParamConfigQuery query);
    Long save(ParamConfigDTO dto);
    void update(ParamConfigDTO dto);
    void delete(Long id);
    void deleteBatch(List<Long> ids);
    void refreshCache();
}
