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
@ApiModel("转送记录分页展示VO")
public class BlindCommSendPageVO {

    @ApiModelProperty("$column.columnComment")
    private Long id;

    @ApiModelProperty("转送用户")
    private Long sendUserId;

    @ApiModelProperty("接收用户")
    private Long recUserId;

    @ApiModelProperty("物品id")
    private Long releId;

    @ApiModelProperty("状态（0待接收，1已接收）")
    private Long status;

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;
}