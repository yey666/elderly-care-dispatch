package com.neusoft.elderlycaredispatch.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neusoft.elderlycaredispatch.entity.HealthWarning;
import com.neusoft.elderlycaredispatch.mapper.HealthWarningMapper;
import com.neusoft.elderlycaredispatch.service.HealthWarningService;
import org.springframework.stereotype.Service;

@Service
public class HealthWarningServiceImpl extends ServiceImpl<HealthWarningMapper, HealthWarning> implements HealthWarningService {
}