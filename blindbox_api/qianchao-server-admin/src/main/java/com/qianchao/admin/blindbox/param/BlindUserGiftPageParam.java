package com.qianchao.admin.blindbox.param;

import com.qianchao.framework.web.param.PageParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import java.util.Date;

/**
 * @author qianchao
 * @date 2024-03-08
 */
@Data
@ApiModel("用户领取礼物分页查询参数")
public class BlindUserGiftPageParam extends PageParam {

    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("礼物id")
    private Long giftId;

    @ApiModelProperty("收获人")
    @Length(max = 255, message = "收获人长度不能超过255")
    private String userName;

    @ApiModelProperty("收货电话")
    @Length(max = 255, message = "收货电话长度不能超过255")
    private String userPhone;

    @ApiModelProperty("收货地址")
    @Length(max = 255, message = "收货地址长度不能超过255")
    private String userAddress;

    @ApiModelProperty("发货单号")
    @Length(max = 255, message = "发货单号长度不能超过255")
    private String courierNum;

    @ApiModelProperty("发货时间")
    private Date courierTime;

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;

}
