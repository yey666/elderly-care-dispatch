package com.neusoft.elderlycaredispatch.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neusoft.elderlycaredispatch.entity.SysUser;
import com.neusoft.elderlycaredispatch.mapper.SysUserMapper;
import com.neusoft.elderlycaredispatch.service.SysUserService;
import org.springframework.stereotype.Service;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {
}