package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @author qianchao
 * @date 2024-02-08
 */
@Data
@ApiModel("礼盒分页展示VO")
public class BlindBoxPageVO {

    @ApiModelProperty("$column.columnComment")
    private Long id;

    @ApiModelProperty("名称")
    private String name;

    @ApiModelProperty("音频")
    private String audio;

    @ApiModelProperty("图片")
    private String img;

    @ApiModelProperty("排序")
    private Integer sort;

    @ApiModelProperty("状态（0正常。1禁用）")
    private Long status;

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;
}