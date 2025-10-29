package cn.huyang.web.service;

import cn.huyang.common.entity.User;
import cn.huyang.core.dto.UserDto;
import com.baomidou.mybatisplus.extension.service.IService;

public interface IUserService extends IService<User> {
    /**
     * 保存用户
     * @param user 用户对象
     */
    void saveAndUpdate(UserDto user);

    /**
     * 根据ID查询用户
     * @param id 用户ID
     * @return 用户对象
     */
    User getUserById(Long id);
}
