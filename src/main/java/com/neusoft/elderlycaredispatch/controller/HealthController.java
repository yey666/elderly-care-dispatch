package com.neusoft.elderlycaredispatch.controller;

import com.neusoft.elderlycaredispatch.common.Result;
import com.neusoft.elderlycaredispatch.entity.HealthRecord;
import com.neusoft.elderlycaredispatch.service.HealthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "健康监测与预警")
@RestController
@RequestMapping("/api/health")
public class HealthController {

    @Autowired
    private HealthService healthService;

    @Operation(summary = "录入健康数据（自动触发预警联动）")
    @PostMapping("/record")
    public Result<String> record(@RequestBody HealthRecord record) {
        healthService.recordHealthData(record);
        return Result.success("健康数据录入成功");
    }
}