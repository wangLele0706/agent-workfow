package com.wzj.domain.rag.repository;

import com.wzj.domain.rag.model.UserRagDocumentEntity;
import com.wzj.infrastructure.repository.MyBatisPlusExtRepository;
import org.apache.ibatis.annotations.Mapper;

/** 用户RAG文档快照仓储接口
 * @author wzj
 * @date 2025-07-22 <br/>
 */
@Mapper
public interface UserRagDocumentRepository extends MyBatisPlusExtRepository<UserRagDocumentEntity> {

}