package com.wzj.domain.rule.repository;

import com.wzj.domain.rule.model.RuleEntity;
import com.wzj.infrastructure.repository.MyBatisPlusExtRepository;
import org.apache.ibatis.annotations.Mapper;

/** 规则仓储接口 */
@Mapper
public interface RuleRepository extends MyBatisPlusExtRepository<RuleEntity> {
}