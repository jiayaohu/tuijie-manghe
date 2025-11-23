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
@ApiModel("商家分页展示VO")
public class BlindBusinessPageVO {

    @ApiModelProperty("$column.columnComment")
    private Long id;

    @ApiModelProperty("商家名称")
    private String name;

    @ApiModelProperty("简称")
    private String nickName;

    @ApiModelProperty("推荐人id")
    private Long recId;

    @ApiModelProperty("认证状态（0，通过，1拒绝）")
    private Long authStatus;

    @ApiModelProperty("城市id")
    private String cityId;

    @ApiModelProperty("商圈id")
    private Long releId;

    @ApiModelProperty("联系人")
    private String contact;

    @ApiModelProperty("联系电话")
    private String phone;

    @ApiModelProperty("管理员电话")
    private String managerPhone;

    @ApiModelProperty("图片")
    private String img;

    @ApiModelProperty("执照")
    private String licenceImg;

    @ApiModelProperty("状态(0正常，1禁用）")
    private Long status;

    @ApiModelProperty("评分")
    private BigDecimal score;

    @ApiModelProperty("可提现金额")
    private BigDecimal balance;

    @ApiModelProperty("总金额")
    private BigDecimal amount;

    @ApiModelProperty("地址")
    private String address;

    @ApiModelProperty("纬度")
    private BigDecimal latitude;

    @ApiModelProperty("经度")
    private BigDecimal longitude;

    @ApiModelProperty("公众号二维码")
    private String gzhCode;

    @ApiModelProperty("企业微信二维码")
    private String qywxCode;

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;

    @ApiModelProperty("审核理由")
    private String authContent;

    private String cityName;

    private String areaName;


    private String shopName;
}