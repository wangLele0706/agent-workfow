package com.wzj.domain.rag.repository;

import com.wzj.domain.rag.model.RagVersionEntity;
import com.wzj.infrastructure.repository.MyBatisPlusExtRepository;
import org.apache.ibatis.annotations.Mapper;

/** RAG版本仓储接口
 * @author wzj
 * @date 2025-07-16 <br/>
 */
@Mapper
public interface RagVersionRepository extends MyBatisPlusExtRepository<RagVersionEntity> {

}