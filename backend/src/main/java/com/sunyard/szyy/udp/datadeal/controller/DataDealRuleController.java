package com.sunyard.szyy.udp.datadeal.controller;

import com.sunyard.szyy.udp.common.PageResult;
import com.sunyard.szyy.udp.common.Result;
import com.sunyard.szyy.udp.datadeal.bean.DataDealRuleDTO;
import com.sunyard.szyy.udp.datadeal.bean.DataDealRuleQuery;
import com.sunyard.szyy.udp.datadeal.entity.DataDealRule;
import com.sunyard.szyy.udp.datadeal.service.DataDealRuleService;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 数据加工规则控制器
 */
@RestController
@RequestMapping("/datadeal/rule")
public class DataDealRuleController {

    @Resource
    private DataDealRuleService dataDealRuleService;

    @GetMapping("/{id}")
    public Result<DataDealRule> getById(@PathVariable Long id) {
        return Result.success(dataDealRuleService.getById(id));
    }

    @GetMapping("/page")
    public Result<PageResult<DataDealRule>> page(DataDealRuleQuery query) {
        return Result.success(dataDealRuleService.page(query));
    }

    @GetMapping("/list")
    public Result<List<DataDealRule>> list(DataDealRuleQuery query) {
        return Result.success(dataDealRuleService.list(query));
    }

    @PostMapping
    public Result<Long> save(@Valid @RequestBody DataDealRuleDTO dto) {
        return Result.success("新增成功", dataDealRuleService.save(dto));
    }

    @PutMapping
    public Result<Void> update(@Valid @RequestBody DataDealRuleDTO dto) {
        dataDealRuleService.update(dto);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        dataDealRuleService.delete(id);
        return Result.success("删除成功", null);
    }

    @DeleteMapping("/batch")
    public Result<Void> deleteBatch(@RequestBody List<Long> ids) {
        dataDealRuleService.deleteBatch(ids);
        return Result.success("批量删除成功", null);
    }

    @PutMapping("/{id}/status/{status}")
    public Result<Void> updateStatus(@PathVariable Long id, @PathVariable Integer status) {
        dataDealRuleService.updateStatus(id, status);
        return Result.success("状态更新成功", null);
    }

    @PostMapping("/{id}/execute")
    public Result<Void> execute(@PathVariable Long id) {
        dataDealRuleService.execute(id);
        return Result.success("加工任务已启动", null);
    }
}
