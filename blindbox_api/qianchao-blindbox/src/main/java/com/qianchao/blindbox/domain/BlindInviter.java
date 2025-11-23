package com.qianchao.blindbox.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.qianchao.common.utils.DateUtils;
import lombok.Data;

import java.util.Date;

/**
 * 用户邀请对象
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@TableName("blind_inviter")
public class BlindInviter {

    /**
     * 主键
     */
    private Long id;

    /**
     * 邀请人id
     */
    private Long userId;

    /**
     * 被邀请人id
     */
    private Long inviterUserId;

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

    /**
     * 推荐人是否为代理(0否，1是)
     */
    private Long recType;

    /**
     * 用户昵称
     */
    @TableField(exist = false)
    private String userName;

    /**
     * 用户头像
     */
    @TableField(exist = false)
    private String userAvatar;

    public BlindInviter() {
    }

    public BlindInviter(Long userId, Long inviterUserId, Long recType) {
        this.userId = userId;
        this.inviterUserId = inviterUserId;
        this.recType = recType;
        this.createUserId = 1L;
        this.createdAt = DateUtils.getNowDate();
    }
}