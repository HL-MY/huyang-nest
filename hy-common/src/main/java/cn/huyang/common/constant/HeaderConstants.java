package cn.huyang.common.constant;

/**
 * 内部请求头常量
 *
 * @author hull
 * @since 2025/10/29 14:22
 */
public class HeaderConstants {

    /**
     * 网关透传的用户ID
     */
    public static final String X_USER_ID = "X-User-Id";

    /**
     * 网关透传的用户名
     */
    public static final String X_USER_NAME = "X-User-Name";

    /**
     * 网关透传的用户角色 (逗号分隔)
     */
    public static final String X_USER_ROLES = "X-User-Roles";

    /**
     * 网关透传的组织标签 (逗号分隔)
     */
    public static final String X_USER_ORG_TAGS = "X-User-OrgTags";
}
