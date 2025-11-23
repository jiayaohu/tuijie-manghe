package com.qianchao.admin.blindbox.param;

import com.qianchao.framework.web.param.PageParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

/**
 * @author qianchao
 * @date 2024-03-08
 */
@Data
@ApiModel("用户地址分页查询参数")
public class BlindUserAddressPageParam extends PageParam {

    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("收货人姓名")
    @Length(max = 32, message = "收货人姓名长度不能超过32")
    private String name;

    @ApiModelProperty("收货人电话")
    @Length(max = 16, message = "收货人电话长度不能超过16")
    private String phone;

    @ApiModelProperty("收货人所在省")
    @Length(max = 64, message = "收货人所在省长度不能超过64")
    private String province;

    @ApiModelProperty("收货人所在市")
    @Length(max = 64, message = "收货人所在市长度不能超过64")
    private String city;

    @ApiModelProperty("收货人所在区")
    @Length(max = 64, message = "收货人所在区长度不能超过64")
    private String district;

    @ApiModelProperty("收货人详细地址")
    @Length(max = 256, message = "收货人详细地址长度不能超过256")
    private String address;

    @ApiModelProperty("是否默认")
    private String isDefault;

}
