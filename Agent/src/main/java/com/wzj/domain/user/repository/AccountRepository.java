package com.wzj.domain.user.repository;

import com.wzj.domain.user.model.AccountEntity;
import com.wzj.infrastructure.repository.MyBatisPlusExtRepository;
import org.apache.ibatis.annotations.Mapper;

/** 账户仓储接口 */
@Mapper
public interface AccountRepository extends MyBatisPlusExtRepository<AccountEntity> {
}