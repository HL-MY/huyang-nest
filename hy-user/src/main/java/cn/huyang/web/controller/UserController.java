package cn.huyang.web.controller;

import cn.huyang.common.entity.User;
import cn.huyang.common.vo.R;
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

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * 【新增】用户注册接口
     * @param user 用户对象，前端通常传递 username 和 password
     * @return 操作结果
     */
    @Operation(summary = "用户注册", description = "创建一个新用户")
    @PostMapping("/register")
    public R<Void> registerUser(@RequestBody User user) {
        //对明文密码进行加密
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);

        //保存用户到数据库
        boolean success = userService.save(user);

        return success ? R.ok(null, "注册成功") : R.fail("注册失败");
    }

    /**
     * 根据ID查询用户
     * @param userId 用户ID
     * @return 用户信息
     */
    @Operation(summary = "根据ID查询用户", description = "通过用户ID获取单个用户详细信息")
    @GetMapping("/{userId}")
    public R<User> getUserById(@PathVariable("userId") Long userId) {
        User user = userService.getById(userId);
        if (user != null) {
            // 为了安全，不返回密码
            user.setPassword(null);
            return R.ok(user);
        }
        return R.fail("用户不存在");
    }
}
