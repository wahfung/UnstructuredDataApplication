package com.sunyard.szyy.udp.filemage.service;

import com.sunyard.szyy.udp.common.PageResult;
import com.sunyard.szyy.udp.filemage.bean.FileInfoQuery;
import com.sunyard.szyy.udp.filemage.entity.FileInfo;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface FileInfoService {
    FileInfo getById(Long id);
    PageResult<FileInfo> page(FileInfoQuery query);
    List<FileInfo> list(FileInfoQuery query);
    FileInfo upload(MultipartFile file, String bucket, String remark);
    byte[] download(Long id);
    void delete(Long id);
    void deleteBatch(List<Long> ids);
}
