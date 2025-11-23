package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @author qianchao
 * @date 2024-03-08
 */
@Data
@ApiModel("用户领取礼物分页展示VO")
public class BlindUserGiftPageVO {

    @ApiModelProperty("$column.columnComment")
    private Long id;

    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("礼物id")
    private Long giftId;

    @ApiModelProperty("收获人")
    private String userName;

    @ApiModelProperty("收货电话")
    private String userPhone;

    @ApiModelProperty("收货地址")
    private String userAddress;

    @ApiModelProperty("发货单号")
    private String courierNum;

    @ApiModelProperty("发货时间")
    private Date courierTime;

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;

    private String giftName;
}