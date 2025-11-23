package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author qianchao
 * @date 2024-03-08
 */
@Data
@ApiModel("礼物分页展示VO")
public class BlindGiftPageVO {

    @ApiModelProperty("$column.columnComment")
    private Long id;

    @ApiModelProperty("名称")
    private String name;

    @ApiModelProperty("封面")
    private String img;

    @ApiModelProperty("库存")
    private Integer inventory;

    @ApiModelProperty("金额")
    private BigDecimal price;

    @ApiModelProperty("状态（0正常，1下架）")
    private Long status;

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;
}