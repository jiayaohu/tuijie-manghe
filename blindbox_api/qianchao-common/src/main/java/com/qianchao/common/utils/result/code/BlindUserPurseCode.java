package com.qianchao.common.utils.result.code;

import com.qianchao.common.utils.result.ResultCodeService;
import lombok.Getter;

/**
 * 用户钱包/收益明细 错误码
 */
@Getter
public enum BlindUserPurseCode implements ResultCodeService {

    USER_PURSE_NULL_ERROR(2401, "您还没有金额可提现", null),

    USER_AMOUNT_LESS_ZERO_ERROR(2402,"提现金额不能小于0.1元",null),

    USER_AMOUNT_MAX_ERROR(2403,"提现金额不能大于账户余额",null),

    USER_AMOUNT_FIX_MAX_ERROR(2404,"提现金额单次不能大于200元",null),

    COMMISSION_NOT_NULL_ERROR(2405,"您已有一笔提现待审核订单！",null),

    RECHARGE_MIN_ERROR(2406,"最低充值金额200元",null),
    ;


    final int code;
    final String message;
    final String err;

    private BlindUserPurseCode(int code, String message, String err) {
        this.code = code;
        this.message = message;
        this.err = err;
    }
}
