package com.neusoft.elderlycaredispatch.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("health_warning")
public class HealthWarning {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long elderlyId;
    private Long healthRecordId;
    private String indicator;
    private BigDecimal value;
    private Integer level; // 1提示 2警告 3紧急
    private String status; // PENDING, PROCESSING, HANDLED
    private Long linkedRequestId; // 联动生成的服务请求ID
    private Long handlerId;
    private String handleRemark;
    private LocalDateTime handleTime;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}