package cn.huyang.common.config;

import cn.huyang.common.filter.AuthenticationHeaderFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * 资源服务器(hy-user, hy-ai等)的通用Spring Security配置
 *
 * @author hull
 * @since 2025/10/29 14:15
 */
@Configuration
@EnableWebSecurity
// 开启 @PreAuthorize("hasRole('ADMIN')") 等方法级权限注解
@EnableGlobalMethodSecurity(prePostEnabled = true)
@RequiredArgsConstructor
public class ResourceServerConfig {

    private final AuthenticationHeaderFilter authenticationHeaderFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. 关闭 CSRF
                .csrf().disable()
                // 2. 设置 Session 为无状态，不使用 Session
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                // 3. 授权配置
                .authorizeRequests(auth -> auth
                        // 对所有请求都进行认证 (认证逻辑在 Filter 中)
                        .anyRequest().authenticated()
                )
                // 4. 添加我们自定义的 Header 过滤器，在标准认证过滤器之前执行
                .addFilterBefore(authenticationHeaderFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    /**
     * 配置 WebSecurity，放行 Swagger 等静态资源
     */
    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return (web) -> web.ignoring().antMatchers(
                "/swagger-ui/**",
                "/swagger-resources/**",
                "/v3/api-docs/**",
                "/doc.html"
                // 您可以添加其他需要放行的路径
        );
    }
}