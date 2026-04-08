package com.wzj.domain.rag.repository;

import com.wzj.domain.rag.model.UserRagEntity;
import com.wzj.infrastructure.repository.MyBatisPlusExtRepository;
import org.apache.ibatis.annotations.Mapper;

/** 用户安装的RAG仓储接口
 * @author wzj
 * @date 2025-07-16 <br/>
 */
@Mapper
public interface UserRagRepository extends MyBatisPlusExtRepository<UserRagEntity> {

}