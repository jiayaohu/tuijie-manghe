package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("盲盒/卡券用户关联分页展示VO")
public class BlindCommUsersPageVO {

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

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;

    @ApiModelProperty("商家名称")
    private String businessName;

    @ApiModelProperty("商家地址")
    private String businessAddress;

    @ApiModelProperty("用户昵称")
    private String userName;

    @ApiModelProperty("用户头像")
    private String userAvatar;

    @ApiModelProperty("用户手机号")
    private String userPhone;

    @ApiModelProperty("金额")
    private BigDecimal price;

    @ApiModelProperty("划线金额")
    private BigDecimal lineationPrice;

    @ApiModelProperty("图片")
    private String coverImg;

    private List coverImgList;

    @ApiModelProperty("卡券/盲盒名称")
    private String commodityName;

    @ApiModelProperty("距离")
    private String distance;

    @ApiModelProperty("视频介绍")
    private String explainVideo;

    @ApiModelProperty("核销用户")
    private String busUserName;
}