package com.qianchao.common.utils.result.code;

import com.qianchao.common.utils.result.ResultCodeService;
import lombok.Getter;

/**
 * 用户错误码
 */
@Getter
public enum BlindUserCode implements ResultCodeService {
    NO_INQUIRE_ACCOUNT_PERMISSION(2201, "没有账号查询权限", null),
    // 手机号不能为空
    PHONE_IS_NULL(2202, "手机号不能为空", null),
    // 手机号已存在
    PHONE_IS_EXIST(2203, "手机号已存在", null),
    // 姓名不能为空
    NAME_IS_NULL(2204, "姓名不能为空", null),

    NO_ADD_USER_PERMISSION(2205, "没有用户开通权限", null),

    USER_BIRTHDAY_PROHIBIT(2206, "生日只可以修改一次",null),

    USER_LOGIN_FAIL(2207, "登陆失败",null),

    USER_STATUS_PROHIBIT(2208, "账号已被停用，请联系管理员启用", null),

    INVITER_USER_ERROR(2209, "您已添加该商家，无需重复添加！", null),
    ;


    final int code;
    final String message;
    final String err;

    private BlindUserCode(int code, String message, String err) {
        this.code = code;
        this.message = message;
        this.err = err;
    }
}
