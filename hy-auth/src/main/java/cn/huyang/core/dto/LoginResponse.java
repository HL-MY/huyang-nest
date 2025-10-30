package cn.huyang.core.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author hull
 * @since 2025/10/29 14:52
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "用户登录响应体")
public class LoginResponse {

    @Schema(description = "JWT Token")
    private String token;
}
