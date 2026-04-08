package com.wzj.gateway.domain.metrics.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import com.wzj.gateway.domain.metrics.entity.ApiInstanceMetricsEntity;

/**
 * API实例指标仓储接口
 * 使用 MyBatis Plus BaseMapper，禁止手写 SQL
 * 
 * @author wzj
 * @since 1.0.0
 */
@Mapper
public interface ApiInstanceMetricsRepository extends BaseMapper<ApiInstanceMetricsEntity> {

} 

