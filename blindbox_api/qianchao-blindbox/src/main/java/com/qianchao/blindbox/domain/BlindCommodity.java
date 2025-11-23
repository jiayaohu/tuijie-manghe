package com.qianchao.blindbox.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 盲盒/卡券对象
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@TableName("blind_commodity")
public class BlindCommodity {

    /**
     * $column.columnComment
     */
    private Long id;

    /**
     * 名称
     */
    private String name;

    /**
     * 关联商家id
     */
    private Long busId;

    /**
     * 分类id
     */
    private Long typeId;

    /**
     * 城市id
     */
    private String cityId;

    /**
     * 商圈id
     */
    private Long releId;

    /**
     * 类型（0盲盒，1卡券）
     */
    private Long type;

    /**
     * 限制性别(0男，1女)
     */
    private Long sex;

    /**
     * 封面图片
     */
    private String coverImg;

    /**
     * 详情图片
     */
    private String detailImg;

    /**
     * 详情内容
     */
    private String content;

    /**
     * 过期时间
     */
    private Date expiredTime;

    /**
     * 状态（0正常，1下架）
     */
    private Long status;

    /**
     * 审核状态(0,待审核，1通过，2拒绝)
     */
    private Long auditStatus;

    /**
     * 发行量
     */
    private Integer hairNum;

    /**
     * 日发行量
     */
    private Integer hairNumDay;

    /**
     * 已发量
     */
    private Integer sentNum;

    /**
     * 已兑量
     */
    private Integer redeNum;

    /**
     * 退卡量
     */
    private Integer returnNum;

    /**
     * 商品金额
     */
    private BigDecimal price;

    /**
     * 划线金额
     */
    private BigDecimal lineationPrice;

    /**
     * 预付金额
     */
    private BigDecimal prepayPrice;

    /**
     * 已用金额
     */
    private BigDecimal usedPrice;

    /**
     * 退还金额
     */
    private BigDecimal returnPrice;

    /**
     * 介绍商品
     */
    private String explainVideo;

    /**
     * 创建人ID
     */
//    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 创建时间
     */
//    @TableField(fill = FieldFill.INSERT)
    private Date createdAt;

    /**
     * 修改人ID
     */
//    @TableField(fill = FieldFill.UPDATE)
    private Long updateUserId;

    /**
     * 修改时间
     */
//    @TableField(fill = FieldFill.UPDATE)
    private Date updatedAt;

    /**
     * 商家名称
     */
    @TableField(exist = false)
    private String businessName;

    /**
     * 商家地址
     */
    @TableField(exist = false)
    private String businessAddress;

    @TableField(exist = false)
    private List urlList;

    /**
     * 券的归属者
     */
    @TableField(exist = false)
    private Long userId;

    /**
     * 用户核销卡券/盲盒id
     */
    @TableField(exist = false)
    private Long userKqId;

    private String provinceId;

    private String areaId;

    @TableField(exist = false)
    private String score;

    @TableField(exist = false)
    private String distance;

    private Long delFlag;

    /**
     * 审核理由
     */
    private String auditContent;
}