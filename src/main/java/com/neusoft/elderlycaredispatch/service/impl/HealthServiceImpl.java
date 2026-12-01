package com.neusoft.elderlycaredispatch.service.impl;

import com.neusoft.elderlycaredispatch.entity.HealthRecord;
import com.neusoft.elderlycaredispatch.entity.HealthWarning;
import com.neusoft.elderlycaredispatch.entity.ServiceRequest;
import com.neusoft.elderlycaredispatch.mapper.HealthRecordMapper;
import com.neusoft.elderlycaredispatch.service.HealthService;
import com.neusoft.elderlycaredispatch.service.HealthWarningService;
import com.neusoft.elderlycaredispatch.service.ServiceRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class HealthServiceImpl implements HealthService {

    @Autowired
    private HealthRecordMapper healthRecordMapper;
    @Autowired
    private HealthWarningService warningService;
    @Autowired
    private ServiceRequestService requestService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void recordHealthData(HealthRecord record) {
        // 1. 先保存健康数据
        if (record.getRecordTime() == null) {
            record.setRecordTime(LocalDateTime.now());
        }
        healthRecordMapper.insert(record);

        // 2. 判断阈值并生成预警
        checkAndGenerateWarning(record);
    }

    private void checkAndGenerateWarning(HealthRecord record) {
        // 简单阈值判断：收缩压 >= 160 为紧急(3)
        if (record.getSystolic() != null && record.getSystolic() >= 160) {
            createWarning(record, "systolic", new BigDecimal(record.getSystolic()), 3);
        }

        // 心率 > 120 为警告(2)
        if (record.getHeartRate() != null && record.getHeartRate() > 120) {
            createWarning(record, "heart_rate", new BigDecimal(record.getHeartRate()), 2);
        }
    }

    private void createWarning(HealthRecord record, String indicator, BigDecimal value, Integer level) {
        // 1. 创建预警记录
        HealthWarning warning = new HealthWarning();
        warning.setElderlyId(record.getElderlyId());
        warning.setHealthRecordId(record.getId());
        warning.setIndicator(indicator);
        warning.setValue(value);
        warning.setLevel(level);
        warning.setStatus("PENDING");

        // 2. 联动核心：如果是紧急预警（3级），自动生成一条服务请求
        if (level == 3) {
            ServiceRequest request = new ServiceRequest();
            request.setElderlyId(record.getElderlyId());
            request.setServiceType("健康关怀"); // 自动生成健康关怀订单
            request.setExpectTime(LocalDateTime.now().plusHours(1)); // 一小时内上门
            request.setUrgency(3); // 紧急
            request.setStatus("PENDING"); // 进入待派单池
            request.setRemark("系统自动生成：老人健康指标（" + indicator + "）严重异常，请紧急核查！");

            // 这里的区域为了演示写死，实际可根据老人档案的 area 来查
            request.setArea("科技园街道");
            request.setAddress("老人档案地址");

            requestService.save(request);

            // 把生成的请求ID绑定到预警记录上
            warning.setLinkedRequestId(request.getId());
        }

        // 保存预警记录
        warningService.save(warning);
    }
}