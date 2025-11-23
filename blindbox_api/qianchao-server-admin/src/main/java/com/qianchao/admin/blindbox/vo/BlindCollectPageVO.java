package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("收藏分页展示VO")
public class BlindCollectPageVO {

    @ApiModelProperty("主键")
    private Long id;

    @ApiModelProperty("关联商家id")
    private Long releId;

    @ApiModelProperty("状态 0-收藏 1-取消")
    private Long status;

    @ApiModelProperty("关联用户id")
    private Long userId;

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;

    @ApiModelProperty("商家名称")
    private String businessName;

    @ApiModelProperty("商家地址")
    private String businessAddress;

    @ApiModelProperty("商家图片")
    private String coverImg;

    private List coverImgList;
}