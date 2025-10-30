package cn.huyang.common.core.model;

import lombok.Data;

import java.io.Serializable;
import java.util.List;
import java.util.Set;

/**
 * 登录用户身份模型 (POJO)
 * 用于在微服务之间传递用户信息
 *
 * @author hull
 * @since 2025/10/29 14:15
 */
@Data
public class LoginUser implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 角色标识 (例如: "ADMIN", "USER")
     */
    private Set<String> roles;

    /**
     * 组织标签 (例如: "PRIVATE_user", "dept1")
     */
    private List<String> orgTags;

}