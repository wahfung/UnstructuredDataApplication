package com.sunyard.szyy.udp.datadeal.dao;

import com.sunyard.szyy.udp.datadeal.bean.DataDealRuleQuery;
import com.sunyard.szyy.udp.datadeal.entity.DataDealRule;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 数据加工规则Mapper接口
 */
@Mapper
public interface DataDealRuleMapper {

    DataDealRule selectById(@Param("id") Long id);

    List<DataDealRule> selectList(@Param("query") DataDealRuleQuery query);

    Long selectCount(@Param("query") DataDealRuleQuery query);

    int insert(DataDealRule rule);

    int updateById(DataDealRule rule);

    int deleteById(@Param("id") Long id);

    int deleteBatchIds(@Param("ids") List<Long> ids);

    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
}
