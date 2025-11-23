package com.qianchao.blindbox.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 抽奖图对象
 *
 * @author qianchao
 * @date 2024-02-23
 */
@Data
@TableName("blind_lottery_img")
public class BlindLotteryImg {

    /**
     * $column.columnComment
     */
    private Long id;

    /**
     * 名称
     */
    private String name;

    /**
     * 图片
     */
    private String img;

    /**
     * 内容
     */
    private String content;

    private String mp3;

    /**
     * 类型（0通用，1生日，2节日）
     */
    private Long type;

    /**
     * 状态（0正常。1禁用）
     */
    private Long status;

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