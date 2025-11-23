package com.qianchao.blindbox.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 订单对象
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@TableName("blind_order")
public class BlindOrder {

    /**
     * $column.columnComment
     */
    private Long id;

    /**
     * 订单号
     */
    private String orderNo;


    /**
     * 城市id
     */
    private String cityId;

    /**
     * 商圈id
     */
    private Long releId;

    /**
     * 推荐人Id
     */
    private Long recId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 商家id
     */
    private Long busId;

    /**
     * 关联卡券/盲盒id
     */
    private Long commId;

    /**
     * 购买/开盒时间
     */
    private Long payType;

    /**
     * 支付金额
     */
    private BigDecimal price;

    /**
     * 购买/开盒时间
     */
    private Date payTime;

    /**
     * 用户类型(0普通，1商家)
     */
    private Long userType;

    /**
     * 类型（0盲盒，1卡券）
     */
    private Long type;

    /**
     * $column.columnComment
     */
    private Long status;

    /**
     * 退卡时间
     */
    private Date refundTime;

    /**
     * 创建人ID
     */
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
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
}