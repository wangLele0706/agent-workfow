package com.wzj.application.rag.assembler;

import com.wzj.application.rag.dto.FileDetailInfoDTO;
import com.wzj.domain.rag.model.FileDetailEntity;
import org.springframework.beans.BeanUtils;

/** 文件详细信息转换器
 * 
 * @author shilong.zang */
public class FileDetailInfoAssembler {

    /** Convert FileDetailEntity to FileDetailInfoDTO */
    public static FileDetailInfoDTO toDTO(FileDetailEntity entity) {
        if (entity == null) {
            return null;
        }
        FileDetailInfoDTO dto = new FileDetailInfoDTO();
        BeanUtils.copyProperties(entity, dto);
        dto.setFileId(entity.getId());
        return dto;
    }
}