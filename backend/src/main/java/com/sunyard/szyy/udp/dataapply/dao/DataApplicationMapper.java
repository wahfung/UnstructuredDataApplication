package com.sunyard.szyy.udp.dataapply.dao;

import com.sunyard.szyy.udp.dataapply.bean.DataApplicationQuery;
import com.sunyard.szyy.udp.dataapply.entity.DataApplication;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface DataApplicationMapper {
    DataApplication selectById(@Param("id") Long id);
    DataApplication selectByCode(@Param("appCode") String appCode);
    List<DataApplication> selectList(@Param("query") DataApplicationQuery query);
    Long selectCount(@Param("query") DataApplicationQuery query);
    int insert(DataApplication app);
    int updateById(DataApplication app);
    int deleteById(@Param("id") Long id);
    int deleteBatchIds(@Param("ids") List<Long> ids);
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
}
