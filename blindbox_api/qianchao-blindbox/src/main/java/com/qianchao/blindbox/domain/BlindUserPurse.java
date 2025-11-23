package com.qianchao.blindbox.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 用户钱包对象
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@TableName("blind_user_purse")
public class BlindUserPurse {

    /**
     * 主键
     */
    private Long id;

    /**
     * 可提现余额
     */
    private BigDecimal balance;

    /**
     * 总额
     */
    private BigDecimal amount;

    /**
     * 关联用户id
     */
    private Long userId;

    /**
     * 身份(0普通，1商家，2代理)
     */
    private Long type;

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

    public BlindUserPurse() {
    }

    public BlindUserPurse(BigDecimal balance, BigDecimal amount, Long userId, Long type, Long createUserId, Date createdAt) {
        this.balance = balance;
        this.amount = amount;
        this.userId = userId;
        this.type = type;
        this.createUserId = createUserId;
        this.createdAt = createdAt;
    }

    public BlindUserPurse(Long userId, Long type, Long createUserId, Date createdAt) {
        this.userId = userId;
        this.type = type;
        this.createUserId = createUserId;
        this.createdAt = createdAt;
    }
}