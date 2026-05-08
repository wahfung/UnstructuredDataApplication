package com.sunyard.szyy.udp.paramconf.dao;

import com.sunyard.szyy.udp.paramconf.bean.ParamConfigQuery;
import com.sunyard.szyy.udp.paramconf.entity.ParamConfig;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ParamConfigMapper {
    ParamConfig selectById(@Param("id") Long id);
    ParamConfig selectByKey(@Param("paramKey") String paramKey);
    List<ParamConfig> selectList(@Param("query") ParamConfigQuery query);
    Long selectCount(@Param("query") ParamConfigQuery query);
    int insert(ParamConfig config);
    int updateById(ParamConfig config);
    int deleteById(@Param("id") Long id);
    int deleteBatchIds(@Param("ids") List<Long> ids);
}
