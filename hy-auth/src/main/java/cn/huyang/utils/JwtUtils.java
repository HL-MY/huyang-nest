package cn.huyang.utils;

import cn.huyang.common.core.model.LoginUser;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * JWT Token 工具类
 *
 * @author hull
 * @since 2025/10/29 15:05
 */
@Component
public class JwtUtils {

    // 从 application.yml 中读取 JWT 配置
    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    // JWT 荷载中的标准字段
    private static final String CLAIM_KEY_USER_ID = "userId";
    private static final String CLAIM_KEY_USERNAME = "username";
    private static final String CLAIM_KEY_ROLES = "roles";
    private static final String CLAIM_KEY_ORG_TAGS = "orgTags";

    /**
     * 根据 LoginUser 信息生成 Token
     *
     * @param loginUser 登录用户信息 (来自 hy-user 服务的 R.data)
     * @return String 类型的 Token
     */
    public String generateToken(LoginUser loginUser) {
        // 1. 创建荷载 Claims
        Map<String, Object> claims = new HashMap<>();
        claims.put(CLAIM_KEY_USER_ID, loginUser.getUserId());
        claims.put(CLAIM_KEY_USERNAME, loginUser.getUsername());
        claims.put(CLAIM_KEY_ROLES, loginUser.getRoles());
        claims.put(CLAIM_KEY_ORG_TAGS, loginUser.getOrgTags());

        // 2. 计算过期时间
        Date expirationDate = new Date(System.currentTimeMillis() + expiration);

        // 3. 生成签名密钥
        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

        // 4. 构建并返回 Token
        return Jwts.builder()
                .setClaims(claims) // 设置自定义荷载
                .setSubject(loginUser.getUsername()) // 设置主题
                .setIssuedAt(new Date()) // 设置签发时间
                .setExpiration(expirationDate) // 设置过期时间
                .signWith(key) // 设置签名算法和密钥
                .compact();
    }
}