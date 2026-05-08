package com.sunyard.szyy.udp.filemage.controller;

import com.sunyard.szyy.udp.common.PageResult;
import com.sunyard.szyy.udp.common.Result;
import com.sunyard.szyy.udp.filemage.bean.FileInfoQuery;
import com.sunyard.szyy.udp.filemage.entity.FileInfo;
import com.sunyard.szyy.udp.filemage.service.FileInfoService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/filemage/file")
public class FileInfoController {

    @Resource
    private FileInfoService fileInfoService;

    @GetMapping("/{id}")
    public Result<FileInfo> getById(@PathVariable Long id) {
        return Result.success(fileInfoService.getById(id));
    }

    @GetMapping("/page")
    public Result<PageResult<FileInfo>> page(FileInfoQuery query) {
        return Result.success(fileInfoService.page(query));
    }

    @GetMapping("/list")
    public Result<List<FileInfo>> list(FileInfoQuery query) {
        return Result.success(fileInfoService.list(query));
    }

    @PostMapping("/upload")
    public Result<FileInfo> upload(@RequestParam("file") MultipartFile file,
                                   @RequestParam(value = "bucket", defaultValue = "default") String bucket,
                                   @RequestParam(value = "remark", required = false) String remark) {
        return Result.success("上传成功", fileInfoService.upload(file, bucket, remark));
    }

    @GetMapping("/download/{id}")
    public void download(@PathVariable Long id, HttpServletResponse response) throws IOException {
        FileInfo fileInfo = fileInfoService.getById(id);
        if (fileInfo == null) {
            response.setContentType("text/plain;charset=UTF-8");
            response.getWriter().write("文件记录不存在");
            return;
        }
        
        byte[] data = fileInfoService.download(id);
        
        // 检查是否返回的是示例内容（文件不存在的情况）
        String content = new String(data, StandardCharsets.UTF_8);
        boolean isDemo = content.startsWith("示例文件内容");
        
        if (isDemo) {
            // 文件不存在，返回文本文件
            String fileName = fileInfo.getOriginalName().replaceAll("\\.[^.]+$", "") + "_说明.txt";
            response.setContentType("text/plain;charset=UTF-8");
            response.setHeader(HttpHeaders.CONTENT_DISPOSITION, 
                "attachment;filename=" + URLEncoder.encode(fileName, StandardCharsets.UTF_8));
        } else {
            // 文件存在，返回原始文件
            response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
            response.setHeader(HttpHeaders.CONTENT_DISPOSITION, 
                "attachment;filename=" + URLEncoder.encode(fileInfo.getOriginalName(), StandardCharsets.UTF_8));
        }
        
        response.getOutputStream().write(data);
        response.getOutputStream().flush();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        fileInfoService.delete(id);
        return Result.success("删除成功", null);
    }

    @DeleteMapping("/batch")
    public Result<Void> deleteBatch(@RequestBody List<Long> ids) {
        fileInfoService.deleteBatch(ids);
        return Result.success("批量删除成功", null);
    }
}
