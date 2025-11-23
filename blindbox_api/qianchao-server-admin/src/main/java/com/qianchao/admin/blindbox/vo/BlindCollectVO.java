package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.hibernate.validator.constraints.Length;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("收藏VO")
public class BlindCollectVO {

    @ApiModelProperty("主键")
    private Long id;

    @ApiModelProperty("关联商家id")
    private Long releId;

    @ApiModelProperty("状态 0-收藏 1-取消")
    private Long status;

    @ApiModelProperty("关联用户id")
    private Long userId;

    @ApiModelProperty("商家名称")
    private String businessName;

    @ApiModelProperty("商家地址")
    private String businessAddress;
}