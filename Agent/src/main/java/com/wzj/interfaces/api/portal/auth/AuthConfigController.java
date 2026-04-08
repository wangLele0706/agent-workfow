package com.wzj.interfaces.api.portal.auth;

import com.wzj.application.auth.dto.AuthConfigDTO;
import com.wzj.application.auth.service.AuthSettingAppService;
import com.wzj.interfaces.api.common.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** 认证配置控制器（用户端） */
@RestController
@RequestMapping("/auth")
public class AuthConfigController {

    private final AuthSettingAppService authSettingAppService;

    public AuthConfigController(AuthSettingAppService authSettingAppService) {
        this.authSettingAppService = authSettingAppService;
    }

    /** 获取可用的认证配置
     * 
     * @return 认证配置 */
    @GetMapping("/config")
    public Result<AuthConfigDTO> getAuthConfig() {
        AuthConfigDTO config = authSettingAppService.getAuthConfig();
        return Result.success(config);
    }
}