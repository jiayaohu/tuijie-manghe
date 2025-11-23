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
 * @date 2024-02-23
 */
@Data
@ApiModel("抽奖图VO")
public class BlindLotteryImgVO {

    @ApiModelProperty("$column.columnComment")
    private Long id;

    @ApiModelProperty("名称")
    @Length(max = 255, message = "名称长度不能超过255")
    private String name;

    @ApiModelProperty("图片")
    @Length(max = 255, message = "图片长度不能超过255")
    private String img;

    @ApiModelProperty("内容")
    @Length(max = 255, message = "内容长度不能超过255")
    private String content;

    @ApiModelProperty("类型（0通用，1生日，2节日）")
    private Long type;

    @ApiModelProperty("状态（0正常。1禁用）")
    private Long status;

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;
}