package com.wzj.domain.agent.repository;

import com.wzj.domain.agent.model.AgentWidgetEntity;
import com.wzj.infrastructure.repository.MyBatisPlusExtRepository;
import org.apache.ibatis.annotations.Mapper;

/** Agent小组件配置仓储接口 */
@Mapper
public interface AgentWidgetRepository extends MyBatisPlusExtRepository<AgentWidgetEntity> {

}