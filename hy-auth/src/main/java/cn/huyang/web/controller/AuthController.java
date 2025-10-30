package cn.huyang.web.controller;

import cn.huyang.common.core.domain.R;
import cn.huyang.web.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author hull
 * @since 2025/10/29 14:08
 */
@Tag(name = "AuthController", description = "认证授权中心 - 负责登录和颁发Token")
@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * 02、用户登录接口
     *
     * @param loginRequest 登录请求体
     * @return R<LoginResponse> 包含Token的响应
     */
    @Operation(summary = "用户登录", description = "使用用户名和密码获取JWT Token")
    @PostMapping("/api/v1/users/login")
    public R<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {

        // 1. 调用Service执行登录逻辑
        // AuthService会负责调用hy-user服务进行验证并生成Token
        String token = authService.login(loginRequest.getUsername(), loginRequest.getPassword());

        // 2. 封装响应DTO
        LoginResponse loginResponse = new LoginResponse(token);

        // 3. 返回统一响应 (假设 R 是您在 hy-common 中定义的)
        return R.ok(loginResponse, "Login successful");
    }
}
