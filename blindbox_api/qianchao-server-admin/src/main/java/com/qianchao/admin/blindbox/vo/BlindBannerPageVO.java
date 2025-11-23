package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @author qianchao
 * @date 2023-12-15
 */
@Data
@ApiModel("轮播图分页展示VO")
public class BlindBannerPageVO {

    @ApiModelProperty("ID")
    private Long id;

    @ApiModelProperty("图片")
    private String imgUrl;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("状态")
    private String status;

    @ApiModelProperty("排序")
    private Integer sort;

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;
}