package com.wzj.domain.rag.service.management;

import com.wzj.domain.rag.model.UserRagFileEntity;
import com.wzj.domain.rag.repository.UserRagFileRepository;
import org.springframework.stereotype.Service;

@Service
public class UserRagFileDomainService {

    private final UserRagFileRepository userRagFileRepository;

    public UserRagFileDomainService(UserRagFileRepository userRagFileRepository) {
        this.userRagFileRepository = userRagFileRepository;
    }

    public UserRagFileEntity getById(String id) {
        return userRagFileRepository.selectById(id);
    }
}
