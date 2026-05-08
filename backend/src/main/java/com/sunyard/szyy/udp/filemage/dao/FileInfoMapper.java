package com.sunyard.szyy.udp.filemage.dao;

import com.sunyard.szyy.udp.filemage.bean.FileInfoQuery;
import com.sunyard.szyy.udp.filemage.entity.FileInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface FileInfoMapper {
    FileInfo selectById(@Param("id") Long id);
    FileInfo selectByMd5(@Param("fileMd5") String fileMd5);
    List<FileInfo> selectList(@Param("query") FileInfoQuery query);
    Long selectCount(@Param("query") FileInfoQuery query);
    int insert(FileInfo fileInfo);
    int updateById(FileInfo fileInfo);
    int deleteById(@Param("id") Long id);
    int deleteBatchIds(@Param("ids") List<Long> ids);
    int incrementDownloadCount(@Param("id") Long id);
}
