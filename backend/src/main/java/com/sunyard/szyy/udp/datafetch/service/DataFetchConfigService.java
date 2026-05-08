package com.sunyard.szyy.udp.datafetch.service;

import com.sunyard.szyy.udp.common.PageResult;
import com.sunyard.szyy.udp.datafetch.bean.DataFetchConfigDTO;
import com.sunyard.szyy.udp.datafetch.bean.DataFetchConfigQuery;
import com.sunyard.szyy.udp.datafetch.entity.DataFetchConfig;

import java.util.List;

/**
 * 数据采集配置服务接口
 */
public interface DataFetchConfigService {

    /**
     * 根据ID查询
     */
    DataFetchConfig getById(Long id);

    /**
     * 分页查询
     */
    PageResult<DataFetchConfig> page(DataFetchConfigQuery query);

    /**
     * 查询列表
     */
    List<DataFetchConfig> list(DataFetchConfigQuery query);

    /**
     * 保存配置
     */
    Long save(DataFetchConfigDTO dto);

    /**
     * 更新配置
     */
    void update(DataFetchConfigDTO dto);

    /**
     * 删除配置
     */
    void delete(Long id);

    /**
     * 批量删除
     */
    void deleteBatch(List<Long> ids);

    /**
     * 更新状态
     */
    void updateStatus(Long id, Integer status);

    /**
     * 执行采集任务
     */
    void execute(Long id);
}
