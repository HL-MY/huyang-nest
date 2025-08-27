package cn.huyang.web.service.Impl;

import cn.huyang.common.entity.User;
import cn.huyang.web.mapper.UserMapper;
import cn.huyang.web.service.IUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {
}
