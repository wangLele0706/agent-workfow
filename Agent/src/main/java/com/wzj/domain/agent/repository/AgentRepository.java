package com.wzj.domain.agent.repository;

import com.wzj.domain.agent.model.AgentEntity;
import com.wzj.infrastructure.repository.MyBatisPlusExtRepository;
import org.apache.ibatis.annotations.Mapper;

/** Agent仓库接口 */
@Mapper
public interface AgentRepository extends MyBatisPlusExtRepository<AgentEntity> {
}