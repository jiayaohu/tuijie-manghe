package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("盲盒/卡券用户关联VO")
public class BlindCommUsersVO {

    @ApiModelProperty("$column.columnComment")
    private Long id;

    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("关联物品id")
    private Long releId;

    @ApiModelProperty("关联商家id")
    private Long busId;

    @ApiModelProperty("状态（0未使用，1已使用，2退卡）")
    private Long status;

    @ApiModelProperty("类型（0盲盒，1卡券）")
    private Long type;

    @ApiModelProperty("兑换时间")
    private Date exchangeTime;

    @ApiModelProperty("服务评分")
    private BigDecimal fwScore;

    @ApiModelProperty("环境评分")
    private BigDecimal hjScore;

    @ApiModelProperty("一致性评分")
    private BigDecimal yzxScore;

    @ApiModelProperty("随机唯一标识")
    private String randomStr;
}