package com.qianchao.blindbox.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 礼盒对象
 *
 * @author qianchao
 * @date 2024-02-08
 */
@Data
@TableName("blind_box")
public class BlindBox {

    /**
     * $column.columnComment
     */
    private Long id;

    /**
     * 名称
     */
    private String name;

    /**
     * 音频
     */
    private String audio;

    /**
     * 图片
     */
    private String img;

    /**
     * 排序
     */
    private Integer sort;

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