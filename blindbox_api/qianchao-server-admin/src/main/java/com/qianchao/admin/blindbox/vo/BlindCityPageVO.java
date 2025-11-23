package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("城市分页展示VO")
public class BlindCityPageVO {

    @ApiModelProperty("$column.columnComment")
    private Integer id;

    @ApiModelProperty("$column.columnComment")
    private Integer parentId;

    @ApiModelProperty("$column.columnComment")
    private String code;

    @ApiModelProperty("$column.columnComment")
    private String name;

    @ApiModelProperty("$column.columnComment")
    private Date createdAt;

    @ApiModelProperty("$column.columnComment")
    private Date updatedAt;
}