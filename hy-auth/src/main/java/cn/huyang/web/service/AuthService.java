package cn.huyang.web.service;

/**
 * @author hull
 * @since 2025/10/29 14:10
 */
public interface AuthService {

    /**
     * 用户登录
     *
     * @param username 用户名
     * @param password 密码
     * @return JWT Token
     */
    String login(String username, String password);
}
