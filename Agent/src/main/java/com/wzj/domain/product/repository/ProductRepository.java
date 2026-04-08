package com.wzj.domain.product.repository;

import com.wzj.domain.product.model.ProductEntity;
import com.wzj.infrastructure.repository.MyBatisPlusExtRepository;
import org.apache.ibatis.annotations.Mapper;

/** 商品仓储接口 */
@Mapper
public interface ProductRepository extends MyBatisPlusExtRepository<ProductEntity> {
}