package com.qianchao.blindbox.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 用户对象
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@TableName("blind_user")
public class BlindUser {

    /**
     * $column.columnComment
     */
    private Long id;

    /**
     * 名称
     */
    private String userName;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 头像
     */
    private String avatar;

    /**
     * 0男，1女
     */
    private Long sex;

    /**
     * 生日
     */
    private String birthday;

    /**
     * openID
     */
    private String openId;

    /**
     * unionID
     */
    private String unionId;

    /**
     * 用户身份（0普通，1商家，2代理）
     */
    private Long userType;

    /**
     * 商家关联id
     */
    private Long releId;

    /**
     * 推荐人id
     */
    private Long recId;

    /**
     * 业务员父ID
     */
    private Long brokerReleId;

    /**
     * 店员父ID
     */
    private Long busReleId;

    /**
     * 最后登陆身份（0普通，1商家，2代理）
     */
    private Long loginType;

    /**
     * 状态（0正常，1停用）
     */
    private Long status;

    /**
     * 免费开盲盒次数(每天都为1)
     */
    private Integer mhNumber;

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

    private Long busStatus;

    /**
     * 是否为店长（0是，1否）
     */
    @TableField(exist = false)
    private String isZh;

    /**
     * 商家收益信息
     */
    @TableField(exist = false)
    private Object busEarnings;

    /**
     * 代理收益信息
     */
    @TableField(exist = false)
    private Object brokerEarnings;

    /**
     * 代理总收入
     */
    @TableField(exist = false)
    private BigDecimal brokerSumPrice;

    @TableField(exist = false)
    private BlindLotteryImg lotteryImg;

    @TableField(exist = false)
    private BigDecimal mhPrice;
}