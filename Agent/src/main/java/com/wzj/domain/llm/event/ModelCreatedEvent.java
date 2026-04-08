package com.wzj.domain.llm.event;

import com.wzj.domain.llm.model.ModelEntity;

/** 模型创建事件
 * 
 * @author wzj
 * @since 1.0.0 */
public class ModelCreatedEvent extends ModelDomainEvent {

    /** 模型实体 */
    private final ModelEntity model;

    public ModelCreatedEvent(String modelId, String userId, ModelEntity model) {
        super(modelId, userId);
        this.model = model;
    }

    public ModelEntity getModel() {
        return model;
    }
}