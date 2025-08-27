package cn.huyang.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * @description 通用安全配置类
 */
@Configuration
public class SecurityConfig {

    /**
     * 配置密码编码器 Bean
     * 这个 Bean 会被发布到 Spring 容器中，
     * 其他任何需要加密或验证密码的模块都可以直接注入使用。
     * @return PasswordEncoder 实例
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}