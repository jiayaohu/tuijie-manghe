package com.qianchao.admin.blindbox.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("盲盒/卡券VO")
public class BlindCommodityVO {

    @ApiModelProperty("$column.columnComment")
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

    @ApiModelProperty("详情内容")
    private String content;

    @ApiModelProperty("过期时间")
    @JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd HH:mm:ss")
    private Date expiredTime;

    @ApiModelProperty("状态（0正常，1下架）")
    private Long status;

    @ApiModelProperty("审核状态(0,待审核，1通过，2拒绝)")
    private Long auditStatus;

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

    @ApiModelProperty("商家名称")
    private String businessName;

    @ApiModelProperty("商家地址")
    private String businessAddress;

    @ApiModelProperty("卡券数量")
    private Integer kqNumber;

    @ApiModelProperty("支付方式")
    private Long payType;

    @ApiModelProperty("封面图片列表")
    private List coverImgList;

    @ApiModelProperty("详情图片列表")
    private List detailImgList;

    @ApiModelProperty("兑换时间")
    private Date dhTime;

    @ApiModelProperty("领取时间")
    private Date lqTime;

    @ApiModelProperty("省id")
    private String provinceId;

    @ApiModelProperty("区id")
    private String areaId;

    @ApiModelProperty("评分")
    private BigDecimal score;

    private BigDecimal fwScore;

    private BigDecimal hjScore;

    private BigDecimal yzxScore;

    @ApiModelProperty("审核理由")
    private String auditContent;

    @ApiModelProperty("讲解视频")
    private String explainVideo;
}