package cn.huyang.web.service.impl;

import cn.huyang.client.UserFeignClient;
import cn.huyang.common.core.domain.R;
import cn.huyang.common.core.model.LoginUser;
import cn.huyang.core.dto.LoginRequest;
import cn.huyang.utils.JwtUtils;
import cn.huyang.web.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;

/**
 * 认证服务实现类
 *
 * @author hull
 * @since 2025/10/29 15:10
 */
@Slf4j
@Service
@RequiredArgsConstructor // 自动注入 final 字段
public class AuthServiceImpl implements AuthService {

    private final UserFeignClient userFeignClient;
    private final JwtUtils jwtUtils;

    @Override
    public String login(String username, String password) {

        // 1. 封装 DTO，准备远程调用
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setUsername(username);
        loginRequest.setPassword(password); // (注意：这里传递的是明文密码)

        log.info("开始远程调用 hy-user 服务进行登录验证...");

        // 2. 通过 Feign 远程调用 hy-user 服务的内部接口
        R<LoginUser> loginResult;
        try {
            loginResult = userFeignClient.internalLogin(loginRequest);
        } catch (Exception e) {
            log.error("远程调用 hy-user 服务失败: {}", e.getMessage());
            throw new BadCredentialsException("User service call failed");
        }

        // 3. 检查 hy-user 的返回结果
        if (loginResult == null || R.isError(loginResult) || loginResult.getData() == null) {
            log.warn("hy-user 服务验证失败: {}", (loginResult != null) ? loginResult.getMsg() : "null response");
            throw new BadCredentialsException("Invalid username or password");
        }

        log.info("hy-user 服务验证成功，准备生成 Token...");

        // 4. 获取 hy-user 返回的完整用户信息
        LoginUser loginUser = loginResult.getData();

        // 5. 使用 JwtUtils 生成 Token
        String token = jwtUtils.generateToken(loginUser);

        // 6. 返回 Token 给 AuthController
        return token;
    }
}
