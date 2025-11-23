package com.qianchao.common.utils.result.code;

import com.qianchao.common.utils.result.ResultCodeService;
import lombok.Getter;

/**
 * 商家错误信息码
 */
@Getter
public enum BlindBusinessCode implements ResultCodeService {
    // 未查询到商家信息
    NO_BUSINESS_INFO(2501, "未查询到商家信息", null),
    // 商户状态审核未通过
    BUSINESS_STATUS_NOT_PASS(2502, "商户状态审核未通过", null),
    // 商户状态审核通过
    BUSINESS_STATUS_PASS(2503, "商户状态审核通过", null),
    // 商户状态审核中
    BUSINESS_STATUS_CHECKING(2504, "商户状态审核中", null);

    final int code;
    final String message;
    final String err;

    private BlindBusinessCode(int code, String message, String err) {
        this.code = code;
        this.message = message;
        this.err = err;
    }
}
