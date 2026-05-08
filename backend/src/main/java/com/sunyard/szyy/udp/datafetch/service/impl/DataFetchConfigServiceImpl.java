package com.sunyard.szyy.udp.datafetch.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.sunyard.szyy.udp.common.PageResult;
import com.sunyard.szyy.udp.datafetch.bean.DataFetchConfigDTO;
import com.sunyard.szyy.udp.datafetch.bean.DataFetchConfigQuery;
import com.sunyard.szyy.udp.datafetch.dao.DataFetchConfigMapper;
import com.sunyard.szyy.udp.datafetch.entity.DataFetchConfig;
import com.sunyard.szyy.udp.datafetch.service.DataFetchConfigService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 数据采集配置服务实现
 */
@Service
public class DataFetchConfigServiceImpl implements DataFetchConfigService {

    private static final Logger logger = LoggerFactory.getLogger(DataFetchConfigServiceImpl.class);

    @Resource
    private DataFetchConfigMapper dataFetchConfigMapper;

    @Override
    public DataFetchConfig getById(Long id) {
        return dataFetchConfigMapper.selectById(id);
    }

    @Override
    public PageResult<DataFetchConfig> page(DataFetchConfigQuery query) {
        Long total = dataFetchConfigMapper.selectCount(query);
        List<DataFetchConfig> list = dataFetchConfigMapper.selectList(query);
        return PageResult.of(query.getPageNum(), query.getPageSize(), total, list);
    }

    @Override
    public List<DataFetchConfig> list(DataFetchConfigQuery query) {
        return dataFetchConfigMapper.selectList(query);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long save(DataFetchConfigDTO dto) {
        DataFetchConfig config = new DataFetchConfig();
        BeanUtil.copyProperties(dto, config);
        config.setCreateTime(LocalDateTime.now());
        config.setUpdateTime(LocalDateTime.now());
        dataFetchConfigMapper.insert(config);
        logger.info("新增数据采集配置: {}", config.getConfigName());
        return config.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(DataFetchConfigDTO dto) {
        if (dto.getId() == null) {
            throw new IllegalArgumentException("配置ID不能为空");
        }
        DataFetchConfig config = new DataFetchConfig();
        BeanUtil.copyProperties(dto, config);
        config.setUpdateTime(LocalDateTime.now());
        dataFetchConfigMapper.updateById(config);
        logger.info("更新数据采集配置: {}", config.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        dataFetchConfigMapper.deleteById(id);
        logger.info("删除数据采集配置: {}", id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteBatch(List<Long> ids) {
        dataFetchConfigMapper.deleteBatchIds(ids);
        logger.info("批量删除数据采集配置: {}", ids);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatus(Long id, Integer status) {
        dataFetchConfigMapper.updateStatus(id, status);
        logger.info("更新数据采集配置状态: id={}, status={}", id, status);
    }

    @Override
    public void execute(Long id) {
        DataFetchConfig config = dataFetchConfigMapper.selectById(id);
        if (config == null) {
            throw new IllegalArgumentException("配置不存在");
        }
        if (config.getStatus() == 0) {
            throw new IllegalArgumentException("配置已禁用，无法执行采集");
        }
        logger.info("开始执行数据采集任务: {}", config.getConfigName());
        // TODO: 实现实际的数据采集逻辑
    }
}
