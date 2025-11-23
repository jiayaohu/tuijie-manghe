package com.qianchao.blindbox.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 转送记录对象
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@TableName("blind_comm_send")
public class BlindCommSend {

    /**
     * $column.columnComment
     */
    private Long id;

    /**
     * 转送用户
     */
    private Long sendUserId;

    /**
     * 接收用户
     */
    private Long recUserId;

    /**
     * 物品id
     */
    private Long releId;

    /**
     * 状态（0待接收，1已接收）
     */
    private Long status;

    private String randomStr;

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

    @TableField(exist = false)
    private String userName;

    public BlindCommSend() {
    }

    public BlindCommSend(Long sendUserId, Long recUserId, Long releId, String randomStr) {
        this.sendUserId = sendUserId;
        this.recUserId = recUserId;
        this.releId = releId;
        this.randomStr = randomStr;
    }
}