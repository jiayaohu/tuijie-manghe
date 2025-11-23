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
@ApiModel("用户地址分页展示VO")
public class BlindUserAddressPageVO {

    @ApiModelProperty("用户地址id")
    private Long id;

    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("收货人姓名")
    private String name;

    @ApiModelProperty("收货人电话")
    private String phone;

    @ApiModelProperty("收货人所在省")
    private String province;

    @ApiModelProperty("收货人所在市")
    private String city;

    @ApiModelProperty("收货人所在区")
    private String district;

    @ApiModelProperty("收货人详细地址")
    private String address;

    @ApiModelProperty("是否默认")
    private String isDefault;

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;
}