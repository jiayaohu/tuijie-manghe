package com.qianchao.blindbox.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 用户地址对象
 *
 * @author qianchao
 * @date 2024-03-08
 */
@Data
@TableName("blind_user_address")
public class BlindUserAddress {

    /**
     * 用户地址id
     */
    private Long id;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 收货人姓名
     */
    private String name;

    /**
     * 收货人电话
     */
    private String phone;

    /**
     * 收货人所在省
     */
    private String province;

    /**
     * 收货人所在市
     */
    private String city;

    /**
     * 收货人所在区
     */
    private String district;

    /**
     * 收货人详细地址
     */
    private String address;

    /**
     * 是否默认
     */
    private String isDefault;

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
}