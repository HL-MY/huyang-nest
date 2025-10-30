package cn.huyang.client;

import cn.huyang.common.core.domain.R;
import cn.huyang.common.core.model.LoginUser;
import cn.huyang.core.dto.LoginRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 用户服务 Feign 客户端
 *
 * @author hull
 * @since 2025/10/29
 */
@FeignClient(name = "hy-user") // (核心) "hy-user" 必须是 hy-user 服务的 application.name
public interface UserFeignClient {

    /**
     * 内部登录验证接口
     * hy-user 服务需要实现一个 "/internal/users/login" 接口
     *
     * @param loginRequest 包含用户名和密码
     * @return 包含用户详细信息(ID, 角色, 标签)的 R 响应
     */
    @PostMapping("/internal/users/login")
    R<LoginUser> internalLogin(@RequestBody LoginRequest loginRequest);

}
