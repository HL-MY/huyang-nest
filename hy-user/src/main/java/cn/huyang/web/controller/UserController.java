package cn.huyang.web.controller;

import cn.huyang.common.entity.User;
import cn.huyang.common.vo.R;
import cn.huyang.core.dto.UserDto;
import cn.huyang.web.service.IUserService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {


    @Autowired
    private IUserService userService;



    /**
     * 用户注册和编辑接口
     * @param user 用户对象，前端通常传递 username 和 password
     * @return 操作结果
     */
    @Operation(summary = "用户注册和编辑", description = "用户注册和编辑接口")
    @PostMapping("/register")
    public R<Void> saveAndUpdate(@RequestBody UserDto user) {
        userService.saveAndUpdate(user);
        return  R.ok(null, "注册成功");
    }

    /**
     * 根据ID查询用户
     * @param userId 用户ID
     * @return 用户信息
     */
    @Operation(summary = "根据ID查询用户", description = "通过用户ID获取单个用户详细信息")
    @GetMapping("/{userId}")
    public R<User> getUserById(@PathVariable("userId") Long userId) {
        User user = userService.getUserById(userId);
        return R.fail("用户不存在");
    }
}
