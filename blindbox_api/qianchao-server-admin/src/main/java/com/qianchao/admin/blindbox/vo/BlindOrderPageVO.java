package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("订单分页展示VO")
public class BlindOrderPageVO {

    @ApiModelProperty("$column.columnComment")
    private Long id;

    @ApiModelProperty("订单号")
    private String orderNo;

    @ApiModelProperty("支付金额")
    private BigDecimal price;

    @ApiModelProperty("城市id")
    private Integer cityId;

    @ApiModelProperty("商圈id")
    private Long releId;

    @ApiModelProperty("推荐人Id")
    private Long recId;

    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("商家id")
    private Long busId;

    @ApiModelProperty("关联卡券/盲盒id")
    private Long commId;

    @ApiModelProperty("购买/开盒时间")
    private Date payTime;

    @ApiModelProperty("用户类型(0普通，1商家)")
    private Long userType;

    @ApiModelProperty("类型（0盲盒，1卡券）")
    private Long type;

    @ApiModelProperty("$column.columnComment")
    private Long status;

    @ApiModelProperty("退卡时间")
    private Date refundTime;

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;
}