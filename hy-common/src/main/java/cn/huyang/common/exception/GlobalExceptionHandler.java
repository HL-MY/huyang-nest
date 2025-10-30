package cn.huyang.common.exception;

import cn.huyang.common.core.domain.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author hull
 * @since 2025/10/29 15:14
 */
@Slf4j
@RestControllerAdvice // 声明为全局异常处理器
public class GlobalExceptionHandler {

    /**
     * 处理登录认证失败 (例如：密码错误)
     * 我们的 AuthService 在验证失败时会主动抛出此异常
     */
    @ExceptionHandler(BadCredentialsException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED) // HTTP 状态码 401
    public R<?> handleBadCredentialsException(BadCredentialsException e) {
        log.warn("登录失败: {}", e.getMessage());
        // 对应 API 设计中的 401 响应
        return R.fail(HttpStatus.UNAUTHORIZED.value(), "Invalid username or password");
    }

}
