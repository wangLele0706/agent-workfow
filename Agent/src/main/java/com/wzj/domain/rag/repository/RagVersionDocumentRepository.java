package com.wzj.domain.rag.repository;

import com.wzj.domain.rag.model.RagVersionDocumentEntity;
import com.wzj.infrastructure.repository.MyBatisPlusExtRepository;
import org.apache.ibatis.annotations.Mapper;

/** RAG版本文档单元仓储接口
 * @author wzj
 * @date 2025-07-16 <br/>
 */
@Mapper
public interface RagVersionDocumentRepository extends MyBatisPlusExtRepository<RagVersionDocumentEntity> {

}