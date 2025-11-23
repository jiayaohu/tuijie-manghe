package com.qianchao.blindbox.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 提成金额记录对象
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@TableName("blind_commission")
public class BlindCommission {

    /**
     *  
     */
    private Long id;

    /**
     * 关联用户id
     */
    private Long userId;

    /**
     * 类型（0发布盲盒，1盲盒结余，2兑换卡券，3提现）
     */
    private Long type;

    /**
     * 状态(0待审核，1通过，2拒绝）
     */
    private Long status;

    /**
     * 金额
     */
    private BigDecimal price;

    /**
     * 用户身份(0用户，1商家，2代理)
     */
    private Long userType;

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

    public BlindCommission() {
    }

    public BlindCommission(Long userId, Long type, Long status, BigDecimal price, Long userType) {
        this.userId = userId;
        this.type = type;
        this.status = status;
        this.price = price;
        this.userType = userType;
    }
    public BlindCommission(Long userId, Long type, BigDecimal price, Long userType,Long createUserId,Date createdAt) {
        this.userId = userId;
        this.type = type;
        this.price = price;
        this.userType = userType;
        this.createUserId = createUserId;
        this.createdAt = createdAt;
    }
}