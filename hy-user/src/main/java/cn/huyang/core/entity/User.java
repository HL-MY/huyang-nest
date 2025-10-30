package cn.huyang.core.entity;

import cn.huyang.common.core.domain.BaseEntity;
import cn.huyang.common.enums.UserStatusEnum;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户实体类
 *
 * @author hull
 * @date 2025/8/20 16:05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("hy_user")
@Schema(description = "用户实体类")
public class User extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "用户ID")
    @TableId(type = IdType.AUTO) // MyBatis-Plus 注解，标记主键自增
    private Long id;

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "密码")
    private String password;

    @Schema(description = "昵称")
    private String nickname;

    @Schema(description = "头像")
    private String avatar;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "状态")
    private UserStatusEnum status;
}
