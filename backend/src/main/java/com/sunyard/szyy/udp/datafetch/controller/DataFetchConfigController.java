package com.sunyard.szyy.udp.datafetch.controller;

import com.sunyard.szyy.udp.common.PageResult;
import com.sunyard.szyy.udp.common.Result;
import com.sunyard.szyy.udp.datafetch.bean.DataFetchConfigDTO;
import com.sunyard.szyy.udp.datafetch.bean.DataFetchConfigQuery;
import com.sunyard.szyy.udp.datafetch.entity.DataFetchConfig;
import com.sunyard.szyy.udp.datafetch.service.DataFetchConfigService;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 数据采集配置控制器
 */
@RestController
@RequestMapping("/datafetch/config")
public class DataFetchConfigController {

    @Resource
    private DataFetchConfigService dataFetchConfigService;

    /**
     * 根据ID查询
     */
    @GetMapping("/{id}")
    public Result<DataFetchConfig> getById(@PathVariable Long id) {
        return Result.success(dataFetchConfigService.getById(id));
    }

    /**
     * 分页查询
     */
    @GetMapping("/page")
    public Result<PageResult<DataFetchConfig>> page(DataFetchConfigQuery query) {
        return Result.success(dataFetchConfigService.page(query));
    }

    /**
     * 查询列表
     */
    @GetMapping("/list")
    public Result<List<DataFetchConfig>> list(DataFetchConfigQuery query) {
        return Result.success(dataFetchConfigService.list(query));
    }

    /**
     * 新增配置
     */
    @PostMapping
    public Result<Long> save(@Valid @RequestBody DataFetchConfigDTO dto) {
        return Result.success("新增成功", dataFetchConfigService.save(dto));
    }

    /**
     * 更新配置
     */
    @PutMapping
    public Result<Void> update(@Valid @RequestBody DataFetchConfigDTO dto) {
        dataFetchConfigService.update(dto);
        return Result.success("更新成功", null);
    }

    /**
     * 删除配置
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        dataFetchConfigService.delete(id);
        return Result.success("删除成功", null);
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/batch")
    public Result<Void> deleteBatch(@RequestBody List<Long> ids) {
        dataFetchConfigService.deleteBatch(ids);
        return Result.success("批量删除成功", null);
    }

    /**
     * 更新状态
     */
    @PutMapping("/{id}/status/{status}")
    public Result<Void> updateStatus(@PathVariable Long id, @PathVariable Integer status) {
        dataFetchConfigService.updateStatus(id, status);
        return Result.success("状态更新成功", null);
    }

    /**
     * 执行采集任务
     */
    @PostMapping("/{id}/execute")
    public Result<Void> execute(@PathVariable Long id) {
        dataFetchConfigService.execute(id);
        return Result.success("采集任务已启动", null);
    }
}
