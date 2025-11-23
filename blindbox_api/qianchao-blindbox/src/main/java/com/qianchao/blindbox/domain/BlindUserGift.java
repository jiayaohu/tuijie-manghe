package com.qianchao.blindbox.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 用户领取礼物对象
 *
 * @author qianchao
 * @date 2024-03-08
 */
@Data
@TableName("blind_user_gift")
public class BlindUserGift {

    /**
     * $column.columnComment
     */
    private Long id;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 礼物id
     */
    private Long giftId;

    /**
     * 收获人
     */
    private String userName;

    /**
     * 收货电话
     */
    private String userPhone;

    /**
     * 收货地址
     */
    private String userAddress;

    /**
     * 发货单号
     */
    private String courierNum;

    /**
     * 发货时间
     */
    private Date courierTime;

    /**
     * 创建人ID
     */
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 创建时间
     */
    private Date createdAt;

    /**
     * 修改人ID
     */
    @TableField(fill = FieldFill.UPDATE)
    private Long updateUserId;

    /**
     * 修改时间
     */
    private Date updatedAt;

    @TableField(exist = false)
    private String giftName;

    @TableField(exist = false)
    private String price;

    @TableField(exist = false)
    private String img;

    public BlindUserGift() {
    }

    public BlindUserGift(Long userId, Long giftId, String userName, String userPhone, String userAddress) {
        this.userId = userId;
        this.giftId = giftId;
        this.userName = userName;
        this.userPhone = userPhone;
        this.userAddress = userAddress;
    }
}