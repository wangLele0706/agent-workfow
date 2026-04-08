package com.wzj.gateway.interfaces.api.controller.external;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import com.wzj.gateway.application.dto.ProjectDTO;
import com.wzj.gateway.application.service.ProjectAppService;
import com.wzj.gateway.interfaces.api.common.Result;
import com.wzj.gateway.interfaces.api.request.ProjectCreateRequest;

import java.util.List;

/**
 * 项目控制器
 * 提供项目相关的REST API接口
 * 
 * @author wzj
 * @since 1.0.0
 */
@RestController
@RequestMapping("/projects")
public class ProjectController {

    private static final Logger logger = LoggerFactory.getLogger(ProjectController.class);

    private final ProjectAppService projectAppService;

    public ProjectController(ProjectAppService projectAppService) {
        this.projectAppService = projectAppService;
    }

    /**
     * 创建项目
     */
    @PostMapping
    public Result<ProjectDTO> createProject(@Valid @RequestBody ProjectCreateRequest request) {
        logger.info("接收创建项目请求: {}", request);

        ProjectDTO result = projectAppService.createProject(request);
        
        logger.info("创建项目成功，项目ID: {}", result.getId());
        return Result.success("项目创建成功", result);
    }

} 

