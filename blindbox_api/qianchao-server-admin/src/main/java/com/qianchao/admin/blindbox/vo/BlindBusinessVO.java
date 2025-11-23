package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("商家VO")
public class BlindBusinessVO {

    @ApiModelProperty("主键")
    private Long id;

    @ApiModelProperty("商家名称")
    @Length(max = 255, message = "商家名称长度不能超过255")
    private String name;

    @ApiModelProperty("简称")
    @Length(max = 255, message = "简称长度不能超过255")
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
    @Length(max = 11, message = "联系电话长度不能超过11位")
    private String phone;

    @ApiModelProperty("管理员电话")
    @Length(max = 11, message = "联系电话长度不能超过11位")
    private String managerPhone;

    @ApiModelProperty("图片")
    private String img;

    @ApiModelProperty("执照")
    @Length(max = 255, message = "执照长度不能超过255")
    private String licenceImg;

    @ApiModelProperty("状态(0正常，1禁用）")
    private Long status;

    @ApiModelProperty("评分")
    private BigDecimal fwScore;

    private BigDecimal hjScore;

    private BigDecimal yzxScore;

    private BigDecimal score;

    @ApiModelProperty("可提现金额")
    private BigDecimal balance;

    @ApiModelProperty("总金额")
    private BigDecimal amount;

    @ApiModelProperty("地址")
    @Length(max = 255, message = "地址长度不能超过255")
    private String address;

    @ApiModelProperty("纬度")
    private String latitude;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("公众号二维码")
    @Length(max = 500, message = "公众号二维码长度不能超过500")
    private String gzhCode;

    @ApiModelProperty("企业微信二维码")
    @Length(max = 500, message = "企业微信二维码长度不能超过500")
    private String qywxCode;

    @ApiModelProperty("盲盒兑换数")
    private Long boxExchange;
    @ApiModelProperty("盲盒销售数")
    private Long boxSales;
    @ApiModelProperty("卡券兑换数")
    private Long cardExchange;
    @ApiModelProperty("卡券销售数")
    private Long cardSales;

    @ApiModelProperty("是否收藏")
    private Integer isCollect;

    @ApiModelProperty("卡券数量")
    private Integer kqNumber;

    @ApiModelProperty("图片类别")
    private List imgList;

    @ApiModelProperty("省id")
    private String provinceId;

    @ApiModelProperty("区id")
    private String areaId;

    @ApiModelProperty("审核理由")
    private String authContent;


    private List licenceImgList;

    private String cityName;

    private String areaName;

    private String shopName;

}