package com.sunyard.szyy.udp.datadeal.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.sunyard.szyy.udp.common.PageResult;
import com.sunyard.szyy.udp.datadeal.bean.DataDealRuleDTO;
import com.sunyard.szyy.udp.datadeal.bean.DataDealRuleQuery;
import com.sunyard.szyy.udp.datadeal.dao.DataDealRuleMapper;
import com.sunyard.szyy.udp.datadeal.entity.DataDealRule;
import com.sunyard.szyy.udp.datadeal.service.DataDealRuleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DataDealRuleServiceImpl implements DataDealRuleService {

    private static final Logger logger = LoggerFactory.getLogger(DataDealRuleServiceImpl.class);

    @Resource
    private DataDealRuleMapper dataDealRuleMapper;

    @Override
    public DataDealRule getById(Long id) {
        return dataDealRuleMapper.selectById(id);
    }

    @Override
    public PageResult<DataDealRule> page(DataDealRuleQuery query) {
        Long total = dataDealRuleMapper.selectCount(query);
        List<DataDealRule> list = dataDealRuleMapper.selectList(query);
        return PageResult.of(query.getPageNum(), query.getPageSize(), total, list);
    }

    @Override
    public List<DataDealRule> list(DataDealRuleQuery query) {
        return dataDealRuleMapper.selectList(query);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long save(DataDealRuleDTO dto) {
        DataDealRule rule = new DataDealRule();
        BeanUtil.copyProperties(dto, rule);
        rule.setCreateTime(LocalDateTime.now());
        rule.setUpdateTime(LocalDateTime.now());
        dataDealRuleMapper.insert(rule);
        logger.info("新增数据加工规则: {}", rule.getRuleName());
        return rule.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(DataDealRuleDTO dto) {
        DataDealRule rule = new DataDealRule();
        BeanUtil.copyProperties(dto, rule);
        rule.setUpdateTime(LocalDateTime.now());
        dataDealRuleMapper.updateById(rule);
        logger.info("更新数据加工规则: {}", rule.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        dataDealRuleMapper.deleteById(id);
        logger.info("删除数据加工规则: {}", id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteBatch(List<Long> ids) {
        dataDealRuleMapper.deleteBatchIds(ids);
        logger.info("批量删除数据加工规则: {}", ids);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatus(Long id, Integer status) {
        dataDealRuleMapper.updateStatus(id, status);
        logger.info("更新数据加工规则状态: id={}, status={}", id, status);
    }

    @Override
    public void execute(Long id) {
        DataDealRule rule = dataDealRuleMapper.selectById(id);
        if (rule == null) {
            throw new IllegalArgumentException("规则不存在");
        }
        logger.info("开始执行数据加工任务: {}", rule.getRuleName());
    }
}
