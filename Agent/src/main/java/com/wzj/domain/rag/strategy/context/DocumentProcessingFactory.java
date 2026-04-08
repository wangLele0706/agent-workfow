package com.wzj.domain.rag.strategy.context;

import com.wzj.domain.rag.model.enums.DocumentProcessingType;
import com.wzj.domain.rag.strategy.DocumentProcessingStrategy;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Map;

/** @author shilong.zang
 * @date 09:39 <br/>
 */
@Service
public class DocumentProcessingFactory {

    @Resource
    private Map<String, DocumentProcessingStrategy> documentProcessingStrategyMap;

    public DocumentProcessingStrategy getDocumentStrategyHandler(String strategy) {
        return documentProcessingStrategyMap.get(DocumentProcessingType.getLabelByValue(strategy));
    }
}
