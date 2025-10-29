package cn.huyang.web.service.Impl;

import cn.huyang.common.entity.User;
import cn.huyang.core.dto.UserDto;
import cn.huyang.web.mapper.UserMapper;
import cn.huyang.web.service.IUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * 保存用户
     *
     * @param user 用户对象
     */
    @Override
    public void saveAndUpdate(UserDto user) {
        User userEntity = new User();
        BeanUtils.copyProperties(user, userEntity);
        userEntity.setPassword(passwordEncoder.encode(user.getPassword()));
        this.saveOrUpdate(userEntity);
    }

    /**
     * 根据ID查询用户
     *
     * @param id 用户ID
     * @return 用户对象
     */
    @Override
    public User getUserById(Long id) {
        return null;
    }
}
