package com.neusoft.elderlycaredispatch.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("health_record")
public class HealthRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long elderlyId;
    private Integer systolic; // 收缩压
    private Integer diastolic; // 舒张压
    private BigDecimal bloodSugar; // 血糖
    private Integer heartRate; // 心率
    private LocalDateTime recordTime;
    private Long recorderId;
    private String recorderRole;
    private LocalDateTime createTime;
}