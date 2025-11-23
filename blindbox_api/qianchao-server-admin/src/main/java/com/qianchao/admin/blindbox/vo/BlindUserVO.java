package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("用户VO")
public class BlindUserVO {

    @ApiModelProperty("$column.columnComment")
    private Long id;

    @ApiModelProperty("名称")
    @Length(max = 255, message = "名称长度不能超过255")
    private String userName;

    @ApiModelProperty("手机号")
    @Length(max = 255, message = "手机号长度不能超过255")
    private String phone;

    @ApiModelProperty("头像")
    @Length(max = 500, message = "头像长度不能超过500")
    private String avatar;

    @ApiModelProperty("0男，1女")
    private Long sex;

    @ApiModelProperty("生日")
    @Length(max = 255, message = "生日长度不能超过255")
    private String birthday;

    @ApiModelProperty("openID")
    @Length(max = 255, message = "openID长度不能超过255")
    private String openId;

    @ApiModelProperty("unionID")
    @Length(max = 255, message = "unionID长度不能超过255")
    private String unionId;

    @ApiModelProperty("用户身份（0普通，1商家，2代理）")
    private Long userType;

    @ApiModelProperty("商家关联id")
    private Long releId;

    @ApiModelProperty("推荐人id")
    private Long recId;

    @ApiModelProperty("最后登陆身份（0普通，1商家，2代理）")
    private Long loginType;

    @ApiModelProperty("状态（0正常，1停用）")
    private Long status;

    @ApiModelProperty("免费开盲盒次数(每天都为1)")
    private Integer mhNumber;

    @ApiModelProperty("业务员父ID")
    private Long brokerReleId;

    @ApiModelProperty("店员父ID")
    private Long busReleId;

    @ApiModelProperty("解密手机号Code")
    private String code;

    @ApiModelProperty("下级账号状态")
    private Long busStatus;
}