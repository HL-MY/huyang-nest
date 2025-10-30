package cn.huyang.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * @description Spring Security 配置类
 */
@Configuration
public class SecurityConfig {

    /**
     * (核心) 注入密码编码器
     * 必须与 hy-auth 模块 中的 Bean 完全一致
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}