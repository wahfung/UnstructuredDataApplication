package com.sunyard.szyy.udp.dataapply.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.sunyard.szyy.udp.common.PageResult;
import com.sunyard.szyy.udp.dataapply.bean.DataApplicationDTO;
import com.sunyard.szyy.udp.dataapply.bean.DataApplicationQuery;
import com.sunyard.szyy.udp.dataapply.dao.DataApplicationMapper;
import com.sunyard.szyy.udp.dataapply.entity.DataApplication;
import com.sunyard.szyy.udp.dataapply.service.DataApplicationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class DataApplicationServiceImpl implements DataApplicationService {

    private static final Logger logger = LoggerFactory.getLogger(DataApplicationServiceImpl.class);

    @Resource
    private DataApplicationMapper dataApplicationMapper;

    @Override
    public DataApplication getById(Long id) {
        return dataApplicationMapper.selectById(id);
    }

    @Override
    public DataApplication getByCode(String code) {
        return dataApplicationMapper.selectByCode(code);
    }

    @Override
    public PageResult<DataApplication> page(DataApplicationQuery query) {
        Long total = dataApplicationMapper.selectCount(query);
        List<DataApplication> list = dataApplicationMapper.selectList(query);
        return PageResult.of(query.getPageNum(), query.getPageSize(), total, list);
    }

    @Override
    public List<DataApplication> list(DataApplicationQuery query) {
        return dataApplicationMapper.selectList(query);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long save(DataApplicationDTO dto) {
        DataApplication app = new DataApplication();
        BeanUtil.copyProperties(dto, app);
        app.setCreateTime(LocalDateTime.now());
        app.setUpdateTime(LocalDateTime.now());
        dataApplicationMapper.insert(app);
        logger.info("新增数据应用: {}", app.getAppName());
        return app.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(DataApplicationDTO dto) {
        DataApplication app = new DataApplication();
        BeanUtil.copyProperties(dto, app);
        app.setUpdateTime(LocalDateTime.now());
        dataApplicationMapper.updateById(app);
        logger.info("更新数据应用: {}", app.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        dataApplicationMapper.deleteById(id);
        logger.info("删除数据应用: {}", id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteBatch(List<Long> ids) {
        dataApplicationMapper.deleteBatchIds(ids);
        logger.info("批量删除数据应用: {}", ids);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatus(Long id, Integer status) {
        dataApplicationMapper.updateStatus(id, status);
        logger.info("更新数据应用状态: id={}, status={}", id, status);
    }

    @Override
    public List<Map<String, Object>> executeQuery(Long id, Map<String, Object> params) {
        DataApplication app = dataApplicationMapper.selectById(id);
        if (app == null) {
            throw new IllegalArgumentException("数据应用不存在");
        }
        logger.info("执行数据查询: app={}, params={}", app.getAppName(), params);
        return new ArrayList<>();
    }
}
