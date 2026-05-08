package com.sunyard.szyy.udp.paramconf.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.sunyard.szyy.udp.common.PageResult;
import com.sunyard.szyy.udp.paramconf.bean.ParamConfigDTO;
import com.sunyard.szyy.udp.paramconf.bean.ParamConfigQuery;
import com.sunyard.szyy.udp.paramconf.dao.ParamConfigMapper;
import com.sunyard.szyy.udp.paramconf.entity.ParamConfig;
import com.sunyard.szyy.udp.paramconf.service.ParamConfigService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ParamConfigServiceImpl implements ParamConfigService {

    private static final Logger logger = LoggerFactory.getLogger(ParamConfigServiceImpl.class);

    @Resource
    private ParamConfigMapper paramConfigMapper;

    @Override
    public ParamConfig getById(Long id) {
        return paramConfigMapper.selectById(id);
    }

    @Override
    public ParamConfig getByKey(String key) {
        return paramConfigMapper.selectByKey(key);
    }

    @Override
    public PageResult<ParamConfig> page(ParamConfigQuery query) {
        Long total = paramConfigMapper.selectCount(query);
        List<ParamConfig> list = paramConfigMapper.selectList(query);
        return PageResult.of(query.getPageNum(), query.getPageSize(), total, list);
    }

    @Override
    public List<ParamConfig> list(ParamConfigQuery query) {
        return paramConfigMapper.selectList(query);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long save(ParamConfigDTO dto) {
        ParamConfig config = new ParamConfig();
        BeanUtil.copyProperties(dto, config);
        config.setCreateTime(LocalDateTime.now());
        config.setUpdateTime(LocalDateTime.now());
        paramConfigMapper.insert(config);
        logger.info("新增参数配置: {}", config.getParamKey());
        return config.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(ParamConfigDTO dto) {
        ParamConfig config = new ParamConfig();
        BeanUtil.copyProperties(dto, config);
        config.setUpdateTime(LocalDateTime.now());
        paramConfigMapper.updateById(config);
        logger.info("更新参数配置: {}", config.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        paramConfigMapper.deleteById(id);
        logger.info("删除参数配置: {}", id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteBatch(List<Long> ids) {
        paramConfigMapper.deleteBatchIds(ids);
        logger.info("批量删除参数配置: {}", ids);
    }

    @Override
    public void refreshCache() {
        logger.info("刷新参数缓存");
    }
}
