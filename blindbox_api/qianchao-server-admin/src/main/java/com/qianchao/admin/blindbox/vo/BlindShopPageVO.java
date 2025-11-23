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
@ApiModel("商圈分页展示VO")
public class BlindShopPageVO {

    @ApiModelProperty("$column.columnComment")
    private Long id;

    @ApiModelProperty("名称")
    private String name;

    @ApiModelProperty("状态(0启用，1禁用)")
    private Long status;

    @ApiModelProperty("城市id")
    private String cityId;

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;
}