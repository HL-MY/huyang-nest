package cn.huyang.core.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

/**
 * @author hull
 * @since 2025/10/29 14:11
 */
@Data
@Schema(description = "用户登录请求体")
public class LoginRequest {

    @Schema(description = "用户名", required = true)
    @NotEmpty(message = "用户名不能为空")
    private String username;

    @Schema(description = "密码", required = true)
    @NotEmpty(message = "密码不能为空")
    private String password;
}
