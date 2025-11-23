package com.qianchao.blindbox.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 盲盒/卡券用户关联对象
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@TableName("blind_comm_users")
public class BlindCommUsers {

    /**
     * $column.columnComment
     */
    private Long id;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 关联物品id
     */
    private Long releId;
    /**
     * 关联商家id
     */
    private Long busId;

    /**
     * 状态（0未使用，1已使用，2退卡）
     */
    private Long status;

    /**
     * 类型（0盲盒，1卡券）
     */
    private Long type;

    /**
     * 兑换时间
     */
    private Date exchangeTime;

    /**
     * 服务评分
     */
    private BigDecimal fwScore;

    /**
     * 环境评分
     */
    private BigDecimal hjScore;

    /**
     * 一致性评分
     */
    private BigDecimal yzxScore;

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
    @TableField(fill = FieldFill.UPDATE)
    private Long updateUserId;

    /**
     * 修改时间
     */
    @TableField(fill = FieldFill.UPDATE)
    private Date updatedAt;

    private String orderNo;

    /**
     * 商家名称
     */
    @TableField(exist = false)
    private String businessName;

    @TableField(exist = false)
    private String commodityName;

    /**
     * 商家地址
     */
    @TableField(exist = false)
    private String businessAddress;

    @TableField(exist = false)
    private String userName;

    @TableField(exist = false)
    private String userAvatar;

    @TableField(exist = false)
    private String userPhone;

    @TableField(exist = false)
    private BigDecimal price;

    @TableField(exist = false)
    private BigDecimal lineationPrice;

    @TableField(exist = false)
    private String coverImg;

    @TableField(exist = false)
    private List coverImgList;

    /**
     * 距离
     */
    @TableField(exist = false)
    private String distance;

    /**
     * 视频介绍
     */
    @TableField(exist = false)
    private String explainVideo;

    @TableField(exist = false)
    private String busUserName;

    public BlindCommUsers() {
    }

    public BlindCommUsers(Long userId, Long releId, Long busId, Long type, Long createUserId, Date createdAt) {
        this.userId = userId;
        this.releId = releId;
        this.busId = busId;
        this.type = type;
        this.createUserId = createUserId;
        this.createdAt = createdAt;
    }
}