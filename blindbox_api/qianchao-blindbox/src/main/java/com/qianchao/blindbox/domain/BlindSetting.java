package com.qianchao.blindbox.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 公共设置对象
 *
 * @author qianchao
 * @date 2023-12-23
 */
@Data
@TableName("blind_setting")
public class BlindSetting {

    /**
     * $column.columnComment
     */
    private String id;

    /**
     * 标题
     */
    private String title;

    /**
     * 类型
     */
    private Long type;

    /**
     * 标识
     */
    private String alias;

    /**
     * 值
     */
    private String value;

    /**
     * $column.columnComment
     */
    private Date createdAt;

    /**
     * $column.columnComment
     */
    private Date updatedAt;

    /**
     * $column.columnComment
     */
    private Date deletedAt;
}