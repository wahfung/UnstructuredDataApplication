package com.sunyard.szyy.udp.filemage.service.impl;

import cn.hutool.core.io.FileUtil;
import cn.hutool.crypto.digest.DigestUtil;
import com.sunyard.szyy.udp.common.PageResult;
import com.sunyard.szyy.udp.filemage.bean.FileInfoQuery;
import com.sunyard.szyy.udp.filemage.dao.FileInfoMapper;
import com.sunyard.szyy.udp.filemage.entity.FileInfo;
import com.sunyard.szyy.udp.filemage.service.FileInfoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Service
public class FileInfoServiceImpl implements FileInfoService {

    private static final Logger logger = LoggerFactory.getLogger(FileInfoServiceImpl.class);

    @Resource
    private FileInfoMapper fileInfoMapper;

    @Value("${file.upload.path:/data/upload}")
    private String uploadPath;

    @Override
    public FileInfo getById(Long id) {
        return fileInfoMapper.selectById(id);
    }

    @Override
    public PageResult<FileInfo> page(FileInfoQuery query) {
        Long total = fileInfoMapper.selectCount(query);
        List<FileInfo> list = fileInfoMapper.selectList(query);
        return PageResult.of(query.getPageNum(), query.getPageSize(), total, list);
    }

    @Override
    public List<FileInfo> list(FileInfoQuery query) {
        return fileInfoMapper.selectList(query);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public FileInfo upload(MultipartFile file, String bucket, String remark) {
        try {
            String originalName = file.getOriginalFilename();
            String suffix = FileUtil.getSuffix(originalName);
            String fileName = UUID.randomUUID().toString().replace("-", "") + "." + suffix;
            String datePath = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
            String relativePath = bucket + "/" + datePath + "/" + fileName;
            String fullPath = uploadPath + "/" + relativePath;

            File dest = new File(fullPath);
            FileUtil.mkParentDirs(dest);
            file.transferTo(dest);

            String md5 = DigestUtil.md5Hex(dest);

            FileInfo fileInfo = new FileInfo();
            fileInfo.setFileName(fileName);
            fileInfo.setOriginalName(originalName);
            fileInfo.setFilePath(relativePath);
            fileInfo.setFileType(suffix);
            fileInfo.setFileSize(file.getSize());
            fileInfo.setFileMd5(md5);
            fileInfo.setBucket(bucket);
            fileInfo.setDownloadCount(0);
            fileInfo.setStatus(1);
            fileInfo.setRemark(remark);
            fileInfo.setCreateTime(LocalDateTime.now());
            fileInfo.setUpdateTime(LocalDateTime.now());

            fileInfoMapper.insert(fileInfo);
            logger.info("文件上传成功: {}", originalName);
            return fileInfo;
        } catch (IOException e) {
            logger.error("文件上传失败", e);
            throw new RuntimeException("文件上传失败");
        }
    }

    @Override
    public byte[] download(Long id) {
        FileInfo fileInfo = fileInfoMapper.selectById(id);
        if (fileInfo == null) {
            throw new IllegalArgumentException("文件记录不存在");
        }
        String fullPath = uploadPath + "/" + fileInfo.getFilePath();
        File file = new File(fullPath);
        if (!file.exists()) {
            // 文件不存在时返回示例文本内容
            logger.warn("文件不存在: {}, 返回示例内容", fullPath);
            String demoContent = "示例文件内容\n\n文件名: " + fileInfo.getOriginalName() + 
                "\n文件类型: " + fileInfo.getFileType() + 
                "\n创建时间: " + fileInfo.getCreateTime() +
                "\n\n注: 实际文件未找到，这是演示内容。";
            return demoContent.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }
        fileInfoMapper.incrementDownloadCount(id);
        return FileUtil.readBytes(fullPath);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        FileInfo fileInfo = fileInfoMapper.selectById(id);
        if (fileInfo != null) {
            String fullPath = uploadPath + "/" + fileInfo.getFilePath();
            FileUtil.del(fullPath);
            fileInfoMapper.deleteById(id);
            logger.info("删除文件: {}", id);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteBatch(List<Long> ids) {
        for (Long id : ids) {
            delete(id);
        }
    }
}
