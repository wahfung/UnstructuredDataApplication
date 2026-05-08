package com.sunyard.szyy.udp.dataapply.service;

import com.sunyard.szyy.udp.common.PageResult;
import com.sunyard.szyy.udp.dataapply.bean.DataApplicationDTO;
import com.sunyard.szyy.udp.dataapply.bean.DataApplicationQuery;
import com.sunyard.szyy.udp.dataapply.entity.DataApplication;
import java.util.List;
import java.util.Map;

public interface DataApplicationService {
    DataApplication getById(Long id);
    DataApplication getByCode(String code);
    PageResult<DataApplication> page(DataApplicationQuery query);
    List<DataApplication> list(DataApplicationQuery query);
    Long save(DataApplicationDTO dto);
    void update(DataApplicationDTO dto);
    void delete(Long id);
    void deleteBatch(List<Long> ids);
    void updateStatus(Long id, Integer status);
    List<Map<String, Object>> executeQuery(Long id, Map<String, Object> params);
}
