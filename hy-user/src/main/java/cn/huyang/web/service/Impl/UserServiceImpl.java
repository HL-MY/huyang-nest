package cn.huyang.web.service.Impl;

import cn.huyang.common.core.model.LoginUser;
import cn.huyang.common.enums.UserStatusEnum;
import cn.huyang.core.dto.UserDto;
import cn.huyang.core.entity.User;
import cn.huyang.web.mapper.UserMapper;
import cn.huyang.web.service.IUserService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    // (注意) 您还需要注入 RoleMapper 和 OrgTagMapper (我们稍后创建)

    @Override
    public void saveAndUpdate(UserDto user) {
        User userEntity = new User();
        BeanUtils.copyProperties(user, userEntity);
        // (核心) 密码加密
        userEntity.setPassword(passwordEncoder.encode(user.getPassword()));
        // (核心) 设置默认状态为正常
        userEntity.setStatus(UserStatusEnum.NORMAL);

        // (TODO) 在这里添加逻辑：
        // 1. 注册时，自动分配 "USER" 角色
        // 2. 注册时，自动创建 "PRIVATE_username" 组织标签

        this.saveOrUpdate(userEntity);
    }

    @Override
    public User getUserById(Long id) {
        // (修正) 实现根据 ID 查询
        return this.getById(id);
    }

    /**
     * (新增) 实现根据用户名查询
     */
    @Override
    public User getUserByUsername(String username) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, username);
        return this.getOne(wrapper);
    }

    /**
     * (新增) 实现内部登录逻辑
     */
    @Override
    public LoginUser login(UserDto userDto) {
        // 1. 根据用户名查询数据库
        User user = getUserByUsername(userDto.getUsername());
        if (user == null) {
            return null; // 用户不存在
        }

        // 2. 验证密码
        // userDto.getPassword() 是明文
        // user.getPassword() 是密文
        if (!passwordEncoder.matches(userDto.getPassword(), user.getPassword())) {
            return null; // 密码错误
        }

        // (TODO) 3. 查询该用户的角色列表 (e.g., ["USER", "ADMIN"])
        Set<String> roles = Set.of("USER"); // 暂时硬编码

        // (TODO) 4. 查询该用户的组织标签 (e.g., ["PRIVATE_user", "dept1"])
        List<String> orgTags = List.of("PRIVATE_" + user.getUsername()); // 暂时硬编码

        // 5. 封装 LoginUser (在 hy-common 中定义)
        LoginUser loginUser = new LoginUser();
        loginUser.setUserId(user.getId());
        loginUser.setUsername(user.getUsername());
        loginUser.setRoles(roles);
        loginUser.setOrgTags(orgTags);

        return loginUser;
    }
}