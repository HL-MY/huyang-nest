//package cn.huyang.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.web.SecurityFilterChain;
//
///**
// * @description Spring Security 配置类
// */
///**
// * @description Spring Security 配置类
// */
//@Configuration
//@EnableWebSecurity
//public class SecurityConfig {
//
//    /**
//     * 【新增】配置密码编码器
//     * 我们使用 BCrypt 强哈希函数，这是 Spring Security 推荐的加密方式。
//     * @return PasswordEncoder 实例
//     */
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//                // 禁用 CSRF 防护，因为我们是无状态的 API
//                .csrf(csrf -> csrf.disable())
//                // 配置请求授权规则
//                .authorizeHttpRequests(authz -> authz
//                        // 【关键】允许任何人访问 Swagger UI 和 API 文档相关的路径
//                        .requestMatchers("/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**").permitAll()
//                        // 【关键】允许任何人访问我们的用户查询接口，方便测试
//                        .requestMatchers("/user/**").permitAll()
//                        .requestMatchers("/ppt/**").permitAll()
//                        .requestMatchers("/**").permitAll()
//                        // 其他任何请求都需要身份认证
//                        .anyRequest().authenticated()
//                );
//
//        return http.build();
//    }
//}
