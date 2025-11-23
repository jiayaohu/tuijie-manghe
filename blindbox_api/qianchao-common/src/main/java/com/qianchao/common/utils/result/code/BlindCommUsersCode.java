package com.qianchao.common.utils.result.code;

import com.qianchao.common.utils.result.ResultCodeService;
import lombok.Getter;

/**
 * 转送卡券 错误码
 */
@Getter
public enum BlindCommUsersCode implements ResultCodeService {

    KQ_USERS_TYPE_ERROR(2301, "未查询到相关信息", null),

    KQ_USERS_STATUS_ERROR(2302, "当前状态不允许转送", null),
    ;



    final int code;
    final String message;
    final String err;

    private BlindCommUsersCode(int code, String message, String err) {
        this.code = code;
        this.message = message;
        this.err = err;
    }
}
