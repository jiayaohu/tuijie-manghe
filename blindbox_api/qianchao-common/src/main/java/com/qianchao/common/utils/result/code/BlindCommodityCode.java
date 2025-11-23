package com.qianchao.common.utils.result.code;

import com.qianchao.common.utils.result.ResultCodeService;
import lombok.Getter;

/**
 * 盲盒/卡券 错误码
 */
@Getter
public enum BlindCommodityCode implements ResultCodeService {
    // 二维码生成失败
    QR_CODE_ERROR(2001, "二维码生成失败", null),
    // 二维码读取失败
    QR_CODE_READ_ERROR(2002, "二维码读取失败", null),
    // 二维码已过期
    QR_CODE_EXPIRED_ERROR(2003, "二维码已过期", null),
    // 二维码已使用
    QR_CODE_USED_ERROR(2004, "该卡券已核销", null),
    // 盲盒暂无评价
    BLIND_NO_EVALUATION_ERROR(2005, "盲盒暂无评价", null),
    // 未查询到相关信息
    NOT_FOUND_ERROR(2006, "未查询到卡券相关信息", null),

    COMMODITY_NULL_ERROR(2007, "该卡券不存在", null),

    COMMODITY_STATUS_ERROR(2008, "该卡券已下架", null),

    MH_NUMBER_ZERO_ERROR(2009, "免费次数已用光", null),

    MH_LOTTERY_ZERO_ERROR(2010, "真不好意思，原来您什么也没抓到！", null),

    MH_PAY_ERROR(2011, "盲盒不支持购买！", null),

    BUS_NULL_ERROR(2012, "该券不属于本商家！！", null),

    USER_PURSE_BALANCE_ERROR(2013, "余额不足！！", null),

    MH_PRICE_ERROR(2014, "金额不一致，请核对！！", null),

    MH_HARVEST_ERROR(2015, "该卡券已被领取！！", null),

    HARVEST_USER_ERROR(2016, "转赠人不能接收！！", null),
    ;


    final int code;
    final String message;
    final String err;

    private BlindCommodityCode(int code, String message, String err) {
        this.code = code;
        this.message = message;
        this.err = err;
    }
}
