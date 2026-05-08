package com.sunyard.szyy.udp.datadeal.service;

import com.sunyard.szyy.udp.common.PageResult;
import com.sunyard.szyy.udp.datadeal.bean.DataDealRuleDTO;
import com.sunyard.szyy.udp.datadeal.bean.DataDealRuleQuery;
import com.sunyard.szyy.udp.datadeal.entity.DataDealRule;

import java.util.List;

/**
 * 数据加工规则服务接口
 */
public interface DataDealRuleService {

    DataDealRule getById(Long id);

    PageResult<DataDealRule> page(DataDealRuleQuery query);

    List<DataDealRule> list(DataDealRuleQuery query);

    Long save(DataDealRuleDTO dto);

    void update(DataDealRuleDTO dto);

    void delete(Long id);

    void deleteBatch(List<Long> ids);

    void updateStatus(Long id, Integer status);

    void execute(Long id);
}
