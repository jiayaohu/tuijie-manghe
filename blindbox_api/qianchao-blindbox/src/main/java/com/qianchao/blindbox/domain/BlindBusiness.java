package com.qianchao.blindbox.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 商家对象
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@TableName("blind_business")
public class BlindBusiness {

    /**
     * $column.columnComment
     */
    private Long id;

    /**
     * 商家名称
     */
    private String name;

    /**
     * 简称
     */
    private String nickName;

    /**
     * 推荐人id
     */
    private Long recId;

    /**
     * 认证状态（0，通过，1拒绝）
     */
    private Long authStatus;

    /**
     * 城市id
     */
    private String cityId;

    /**
     * 商圈id
     */
    private Long releId;

    /**
     * 联系人
     */
    private String contact;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 管理员电话
     */
    private String managerPhone;

    /**
     * 图片
     */
    private String img;

    /**
     * 执照
     */
    private String licenceImg;

    /**
     * 状态(0正常，1禁用）
     */
    private Long status;

    /**
     * 评分
     */
    private BigDecimal score;

    /**
     * 可提现金额
     */
    private BigDecimal balance;

    /**
     * 总金额
     */
    private BigDecimal amount;

    /**
     * 地址
     */
    private String address;

    /**
     * 纬度
     */
    private String latitude;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 公众号二维码
     */
    private String gzhCode;

    /**
     * 企业微信二维码
     */
    private String qywxCode;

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
    @TableField(fill = FieldFill.UPDATE)
    private Long updateUserId;

    /**
     * 修改时间
     */
    @TableField(fill = FieldFill.UPDATE)
    private Date updatedAt;

    /**
     * 审核理由
     */
    private String authContent;

    private String provinceId;

    private String areaId;

    @TableField(exist = false)
    private String cityName;

    @TableField(exist = false)
    private String areaName;

    @TableField(exist = false)
    private String shopName;
}