package com.qianchao.admin.blindbox.param;

import com.qianchao.framework.web.param.PageParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("盲盒/卡券分页查询参数")
public class BlindCommodityPageParam extends PageParam {

    private Long id;

    @ApiModelProperty("名称")
    @Length(max = 255, message = "名称长度不能超过255")
    private String name;

    @ApiModelProperty("关联商家id")
    private Long busId;

    @ApiModelProperty("分类id")
    private Long typeId;

    @ApiModelProperty("城市id")
    private String cityId;

    @ApiModelProperty("商圈id")
    private Long releId;

    @ApiModelProperty("类型（0盲盒，1卡券）")
    private Long type;

    @ApiModelProperty("限制性别(0男，1女)")
    private Long sex;

    @ApiModelProperty("封面图片")
    private String coverImg;

    @ApiModelProperty("详情图片")
    private String detailImg;

    @ApiModelProperty("过期时间")
    private Date expiredTime;

    @ApiModelProperty("状态（0正常，1下架）")
    private Long status;

    @ApiModelProperty("审核状态(0,待审核，1通过，2拒绝)")
    private Long auditStatus;

    @ApiModelProperty("支付方式(0余额，1微信)")
    private Long payType;

    @ApiModelProperty("发行量")
    private Integer hairNum;

    @ApiModelProperty("日发行量")
    private Integer hairNumDay;

    @ApiModelProperty("已发量")
    private Integer sentNum;

    @ApiModelProperty("已兑量")
    private Integer redeNum;

    @ApiModelProperty("退卡量")
    private Integer returnNum;

    @ApiModelProperty("商品金额")
    private BigDecimal price;

    @ApiModelProperty("划线金额")
    private BigDecimal lineationPrice;

    @ApiModelProperty("预付金额")
    private BigDecimal prepayPrice;

    @ApiModelProperty("已用金额")
    private BigDecimal usedPrice;

    @ApiModelProperty("退还金额")
    private BigDecimal returnPrice;

    @ApiModelProperty("讲解视频")
    private String explainVideo;

    @ApiModelProperty("是否开启附近（1开启）")
    private Integer isNear;

    @ApiModelProperty("是否开启排名（1开启）")
    private Integer isRanking;

    @ApiModelProperty("省id")
    private String provinceId;

    @ApiModelProperty("区id")
    private String areaId;

    private String latitude;

    private String longitude;
}
