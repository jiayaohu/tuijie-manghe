package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("邀请海报分页展示VO")
public class BlindPostersPageVO {

    @ApiModelProperty("ID")
    private Long id;

    @ApiModelProperty("图片")
    private String imgUrl;

    @ApiModelProperty("状态")
    private Long status;

    @ApiModelProperty("排序")
    private Integer sort;

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;
}