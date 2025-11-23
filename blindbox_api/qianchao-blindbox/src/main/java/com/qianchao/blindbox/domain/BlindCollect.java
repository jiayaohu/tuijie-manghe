package com.qianchao.blindbox.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 收藏对象
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@TableName("blind_collect")
public class BlindCollect {

    /**
     * 主键
     */
    private Long id;

    /**
     * 关联商家id
     */
    private Long releId;

    /**
     * 状态 0-收藏 1-取消
     */
    private Long status;

    /**
     * 关联用户id
     */
    private Long userId;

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
     * 商家名称
     */
    @TableField(exist = false)
    private String businessName;

    /**
     * 商家地址
     */
    @TableField(exist = false)
    private String businessAddress;

    @TableField(exist = false)
    private String coverImg;

    @TableField(exist = false)
    private List coverImgList;
}