package com.qianchao.blindbox.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 商圈对象
 *
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@TableName("blind_shop")
public class BlindShop {

    /**
     * $column.columnComment
     */
    private Long id;

    /**
     * 名称
     */
    private String name;

    /**
     * 状态(0启用，1禁用)
     */
    private Long status;

    /**
     * 城市id
     */
    private String cityId;

    /**
     * 省id
     */
    private String provinceId;

    /**
     * 区id
     */
    private String areaId;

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
}