package cn.huyang.common.utils;

import cn.huyang.common.core.model.LoginUser;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * 安全服务工具类
 *
 * @author hull
 * @since 2025/10/29 14:22
 */
public class SecurityUtils {

    /**
     * 获取当前认证信息
     *
     * @return Authentication
     */
    public static Authentication getAuthentication() {
        return SecurityContextHolder.getContext().getAuthentication();
    }

    /**
     * 获取当前登录的用户模型 (LoginUser)
     *
     * @return LoginUser
     */
    public static LoginUser getLoginUser() {
        Authentication authentication = getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof LoginUser)) {
            return null; // 或者抛出异常，取决于业务需求
        }
        return (LoginUser) authentication.getPrincipal();
    }

    /**
     * 获取当前登录的用户ID
     *
     * @return 用户ID
     */
    public static Long getUserId() {
        LoginUser loginUser = getLoginUser();
        return loginUser != null ? loginUser.getUserId() : null;
    }

    /**
     * 获取当前登录的用户名
     *
     * @return 用户名
     */
    public static String getUsername() {
        LoginUser loginUser = getLoginUser();
        return loginUser != null ? loginUser.getUsername() : "system"; // 默认system
    }

    /**
     * 检查当前用户是否拥有特定角色
     *
     * @param role 角色标识
     * @return boolean
     */
    public static boolean hasRole(String role) {
        LoginUser loginUser = getLoginUser();
        return loginUser != null && loginUser.getRoles() != null && loginUser.getRoles().contains(role);
    }
}
