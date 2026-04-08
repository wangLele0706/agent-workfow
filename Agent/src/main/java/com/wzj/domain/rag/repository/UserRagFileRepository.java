package com.wzj.domain.rag.repository;

import com.wzj.domain.rag.model.UserRagFileEntity;
import com.wzj.infrastructure.repository.MyBatisPlusExtRepository;
import org.apache.ibatis.annotations.Mapper;

/** 用户RAG文件快照仓储接口
 * @author wzj
 * @date 2025-07-22 <br/>
 */
@Mapper
public interface UserRagFileRepository extends MyBatisPlusExtRepository<UserRagFileEntity> {

}