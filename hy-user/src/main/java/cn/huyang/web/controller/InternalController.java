package cn.huyang.web.controller;

import cn.huyang.common.core.domain.R;
import cn.huyang.common.core.model.LoginUser;
import cn.huyang.core.dto.UserDto;
import cn.huyang.web.service.IUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 内部控制器
 * 仅供微服务之间 Feign 调用，不通过网关暴露
 *
 * @author hull
 * @since 2025/10/29 16:14
 */
@Tag(name = "InternalController", description = "内部 Feign 接口")
@RestController
@RequestMapping("/internal/users")
@RequiredArgsConstructor
public class InternalController {

    private final IUserService userService;

    /**
     * (核心) 供 hy-auth 调用的登录验证接口
     * 对应 UserFeignClient
     */
    @Operation(summary = "内部登录验证", description = "供 hy-auth 服务远程调用")
    @PostMapping("/login")
    public R<LoginUser> internalLogin(@RequestBody UserDto userDto) {

        LoginUser loginUser = userService.login(userDto);

        if (loginUser == null) {
            return R.fail("Invalid username or password");
        }

        return R.ok(loginUser);
    }
}