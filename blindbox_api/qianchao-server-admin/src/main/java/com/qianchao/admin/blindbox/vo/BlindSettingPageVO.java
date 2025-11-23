package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @author qianchao
 * @date 2023-12-23
 */
@Data
@ApiModel("公共设置分页展示VO")
public class BlindSettingPageVO {

    @ApiModelProperty("$column.columnComment")
    private String id;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("类型")
    private Long type;

    @ApiModelProperty("标识")
    private String alias;

    @ApiModelProperty("值")
    private String value;

    @ApiModelProperty("$column.columnComment")
    private Date createdAt;

    @ApiModelProperty("$column.columnComment")
    private Date updatedAt;

    @ApiModelProperty("$column.columnComment")
    private Date deletedAt;
}