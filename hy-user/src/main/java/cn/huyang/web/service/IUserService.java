package cn.huyang.web.service;

import cn.huyang.common.core.model.LoginUser;
import cn.huyang.core.entity.User;
import cn.huyang.core.dto.UserDto;
import com.baomidou.mybatisplus.extension.service.IService;

public interface IUserService extends IService<User> {

    void saveAndUpdate(UserDto user);

    User getUserById(Long id);

    /**
     * (新增) 根据用户名查询用户
     * @param username 用户名
     * @return User 实体
     */
    User getUserByUsername(String username);

    /**
     * (新增) 内部登录验证
     * @param userDto 包含用户名和明文密码
     * @return 包含角色和标签的 LoginUser
     */
    LoginUser login(UserDto userDto);
}
