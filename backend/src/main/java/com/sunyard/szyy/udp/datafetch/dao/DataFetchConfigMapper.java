package com.sunyard.szyy.udp.datafetch.dao;

import com.sunyard.szyy.udp.datafetch.bean.DataFetchConfigQuery;
import com.sunyard.szyy.udp.datafetch.entity.DataFetchConfig;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 数据采集配置Mapper接口
 */
@Mapper
public interface DataFetchConfigMapper {

    /**
     * 根据ID查询
     */
    DataFetchConfig selectById(@Param("id") Long id);

    /**
     * 条件查询列表
     */
    List<DataFetchConfig> selectList(@Param("query") DataFetchConfigQuery query);

    /**
     * 统计数量
     */
    Long selectCount(@Param("query") DataFetchConfigQuery query);

    /**
     * 插入记录
     */
    int insert(DataFetchConfig config);

    /**
     * 更新记录
     */
    int updateById(DataFetchConfig config);

    /**
     * 删除记录
     */
    int deleteById(@Param("id") Long id);

    /**
     * 批量删除
     */
    int deleteBatchIds(@Param("ids") List<Long> ids);

    /**
     * 更新状态
     */
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
}
