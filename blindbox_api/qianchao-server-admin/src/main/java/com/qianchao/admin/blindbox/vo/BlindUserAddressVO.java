package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;

/**
 * @author qianchao
 * @date 2024-03-08
 */
@Data
@ApiModel("用户地址VO")
public class BlindUserAddressVO {

    @ApiModelProperty("用户地址id")
    private Long id;

    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("收货人姓名")
    @NotBlank(message = "收货人姓名不能为空")
    @Length(max = 32, message = "收货人姓名长度不能超过32")
    private String name;

    @ApiModelProperty("收货人电话")
    @NotBlank(message = "收货人电话不能为空")
    @Length(max = 16, message = "收货人电话长度不能超过16")
    private String phone;

    @ApiModelProperty("收货人所在省")
    @NotBlank(message = "收货人所在省不能为空")
    @Length(max = 64, message = "收货人所在省长度不能超过64")
    private String province;

    @ApiModelProperty("收货人所在市")
    @NotBlank(message = "收货人所在市不能为空")
    @Length(max = 64, message = "收货人所在市长度不能超过64")
    private String city;

    @ApiModelProperty("收货人所在区")
    @NotBlank(message = "收货人所在区不能为空")
    @Length(max = 64, message = "收货人所在区长度不能超过64")
    private String district;

    @ApiModelProperty("收货人详细地址")
    @NotBlank(message = "收货人详细地址不能为空")
    @Length(max = 256, message = "收货人详细地址长度不能超过256")
    private String address;

    @ApiModelProperty("是否默认")
    @NotBlank(message = "是否默认不能为空")
    private String isDefault;
}