package com.qianchao.common.utils.result.code;

import com.qianchao.common.utils.result.ResultCodeService;
import lombok.Getter;

/**
 * 商家错误信息码
 */
@Getter
public enum BlindOrderCode implements ResultCodeService {
    // 未查询到商家信息
    ORDER_NULL_ERROR(2601, "未查询到订单信息", null),

    ORDER_STATUS_ERROR(2602, "当前订单不允许退款", null),

    ORDER_REFUND_ERROR(2603, "退款失败", null),

    GIFT_NUMBER_ERROR(2604, "当前礼物库存为空", null),
    ;

    final int code;
    final String message;
    final String err;

    private BlindOrderCode(int code, String message, String err) {
        this.code = code;
        this.message = message;
        this.err = err;
    }
}
