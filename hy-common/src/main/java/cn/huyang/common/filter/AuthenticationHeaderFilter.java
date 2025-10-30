package cn.huyang.common.filter;

import cn.huyang.common.constant.HeaderConstants;
import cn.huyang.common.core.model.LoginUser;
// 保证这里没有 fastjson2 的 import，因为代码里没有用到它
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

// (核心修改) 确认所有的 import 都是 'jakarta' 开头
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/**
 * 认证头过滤器
 * 读取网关转发过来的请求头，并将其设置到 Spring Security 上下文中
 *
 * @author hull
 * @since 2025/10/29 14:24
 */
@Component
public class AuthenticationHeaderFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // 1. 从请求头获取用户信息
        String userIdStr = request.getHeader(HeaderConstants.X_USER_ID);
        String username = request.getHeader(HeaderConstants.X_USER_NAME);
        String rolesStr = request.getHeader(HeaderConstants.X_USER_ROLES);
        String orgTagsStr = request.getHeader(HeaderConstants.X_USER_ORG_TAGS);

        // 2. 如果没有用户ID，直接放行
        if (StringUtils.isBlank(userIdStr)) {
            filterChain.doFilter(request, response);
            return;
        }

        // 3. 封装 LoginUser 对象
        LoginUser loginUser = new LoginUser();
        loginUser.setUserId(Long.parseLong(userIdStr));
        loginUser.setUsername(username);

        Set<String> roles = StringUtils.isNotBlank(rolesStr) ?
                Set.of(rolesStr.split(",")) : Collections.emptySet();
        List<String> orgTags = StringUtils.isNotBlank(orgTagsStr) ?
                List.of(orgTagsStr.split(",")) : Collections.emptyList();

        loginUser.setRoles(roles);
        loginUser.setOrgTags(orgTags);

        // 4. 创建 Spring Security 的 Authentication 对象
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                loginUser,
                null,
                AuthorityUtils.createAuthorityList(rolesStr)
        );

        // 5. 将 Authentication 对象设置到 Spring Security 上下文中
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 6. 放行请求
        filterChain.doFilter(request, response);
    }
}