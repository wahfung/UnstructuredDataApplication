package com.sunyard.szyy.udp.paramconf.controller;

import com.sunyard.szyy.udp.common.PageResult;
import com.sunyard.szyy.udp.common.Result;
import com.sunyard.szyy.udp.paramconf.bean.ParamConfigDTO;
import com.sunyard.szyy.udp.paramconf.bean.ParamConfigQuery;
import com.sunyard.szyy.udp.paramconf.entity.ParamConfig;
import com.sunyard.szyy.udp.paramconf.service.ParamConfigService;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/paramconf/config")
public class ParamConfigController {

    @Resource
    private ParamConfigService paramConfigService;

    @GetMapping("/{id}")
    public Result<ParamConfig> getById(@PathVariable Long id) {
        return Result.success(paramConfigService.getById(id));
    }

    @GetMapping("/key/{key}")
    public Result<ParamConfig> getByKey(@PathVariable String key) {
        return Result.success(paramConfigService.getByKey(key));
    }

    @GetMapping("/page")
    public Result<PageResult<ParamConfig>> page(ParamConfigQuery query) {
        return Result.success(paramConfigService.page(query));
    }

    @GetMapping("/list")
    public Result<List<ParamConfig>> list(ParamConfigQuery query) {
        return Result.success(paramConfigService.list(query));
    }

    @PostMapping
    public Result<Long> save(@Valid @RequestBody ParamConfigDTO dto) {
        return Result.success("新增成功", paramConfigService.save(dto));
    }

    @PutMapping
    public Result<Void> update(@Valid @RequestBody ParamConfigDTO dto) {
        paramConfigService.update(dto);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        paramConfigService.delete(id);
        return Result.success("删除成功", null);
    }

    @DeleteMapping("/batch")
    public Result<Void> deleteBatch(@RequestBody List<Long> ids) {
        paramConfigService.deleteBatch(ids);
        return Result.success("批量删除成功", null);
    }

    @PostMapping("/refresh")
    public Result<Void> refreshCache() {
        paramConfigService.refreshCache();
        return Result.success("缓存刷新成功", null);
    }
}
