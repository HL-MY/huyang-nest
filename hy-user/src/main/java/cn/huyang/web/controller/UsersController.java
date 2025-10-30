package cn.huyang.web.controller;

import cn.huyang.common.core.domain.R;
import cn.huyang.common.utils.SecurityUtils; // (核心) 导入 SecurityUtils
import cn.huyang.core.dto.UserDto;
import cn.huyang.core.entity.User;
import cn.huyang.web.service.IUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "UsersController", description = "公共用户接口 (注册, 获取个人信息等)")
@RestController
@RequestMapping("/users") // (修改) 路径改为 /users (复数)
@RequiredArgsConstructor
public class UsersController {

    private final IUserService userService;

    /**
     * 01、用户注册接口
     * 对应 API: POST /api/v1/users/register
     */
    @Operation(summary = "用户注册", description = "用户注册接口")
    @PostMapping("/register") // 路径改为 /register
    public R<Void> register(@RequestBody UserDto user) { // (使用 UserDto)
        // (TODO) 检查用户名是否已存在
        userService.saveAndUpdate(user);
        return R.ok(null, "User registered successfully");
    }

    /**
     * 03、获取用户信息接口
     * 对应 API: GET /api/v1/users/me
     */
    @Operation(summary = "获取当前用户信息", description = "获取当前登录用户的详细信息")
    @GetMapping("/me") // 路径改为 /me
    public R<User> getMyInfo() {
        // (核心修改) 从 SecurityContext 获取用户ID，而不是参数
        Long userId = SecurityUtils.getUserId();
        if (userId == null) {
            return R.fail(401, "Unauthorized");
        }

        User user = userService.getUserById(userId);
        if (user == null) {
            return R.fail("User not found");
        }

        // (安全) 隐藏密码
        user.setPassword(null);
        return R.ok(user);
    }

}