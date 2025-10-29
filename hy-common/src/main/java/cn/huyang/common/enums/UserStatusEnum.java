package cn.huyang.common.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * @description 用户状态枚举
 */
public enum UserStatusEnum {

    NORMAL(0, "正常"),

    DISABLED(1, "停用");

    @EnumValue
    private final Integer code;

    @JsonValue
    private final String desc;

    UserStatusEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
