package com.sunyard.szyy.udp.dataapply.controller;

import com.sunyard.szyy.udp.common.PageResult;
import com.sunyard.szyy.udp.common.Result;
import com.sunyard.szyy.udp.dataapply.bean.DataApplicationDTO;
import com.sunyard.szyy.udp.dataapply.bean.DataApplicationQuery;
import com.sunyard.szyy.udp.dataapply.entity.DataApplication;
import com.sunyard.szyy.udp.dataapply.service.DataApplicationService;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/dataapply/app")
public class DataApplicationController {

    @Resource
    private DataApplicationService dataApplicationService;

    @GetMapping("/{id}")
    public Result<DataApplication> getById(@PathVariable Long id) {
        return Result.success(dataApplicationService.getById(id));
    }

    @GetMapping("/code/{code}")
    public Result<DataApplication> getByCode(@PathVariable String code) {
        return Result.success(dataApplicationService.getByCode(code));
    }

    @GetMapping("/page")
    public Result<PageResult<DataApplication>> page(DataApplicationQuery query) {
        return Result.success(dataApplicationService.page(query));
    }

    @GetMapping("/list")
    public Result<List<DataApplication>> list(DataApplicationQuery query) {
        return Result.success(dataApplicationService.list(query));
    }

    @PostMapping
    public Result<Long> save(@Valid @RequestBody DataApplicationDTO dto) {
        return Result.success("新增成功", dataApplicationService.save(dto));
    }

    @PutMapping
    public Result<Void> update(@Valid @RequestBody DataApplicationDTO dto) {
        dataApplicationService.update(dto);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        dataApplicationService.delete(id);
        return Result.success("删除成功", null);
    }

    @DeleteMapping("/batch")
    public Result<Void> deleteBatch(@RequestBody List<Long> ids) {
        dataApplicationService.deleteBatch(ids);
        return Result.success("批量删除成功", null);
    }

    @PutMapping("/{id}/status/{status}")
    public Result<Void> updateStatus(@PathVariable Long id, @PathVariable Integer status) {
        dataApplicationService.updateStatus(id, status);
        return Result.success("状态更新成功", null);
    }

    @PostMapping("/{id}/query")
    public Result<List<Map<String, Object>>> executeQuery(@PathVariable Long id, @RequestBody Map<String, Object> params) {
        return Result.success(dataApplicationService.executeQuery(id, params));
    }
}
