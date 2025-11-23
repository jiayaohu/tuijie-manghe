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
 * @date 2023-12-15
 */
@Data
@ApiModel("轮播图VO")
public class BlindBannerVO {

    @ApiModelProperty("ID")
    private Long id;

    @ApiModelProperty("图片")
    @NotBlank(message = "图片不能为空")
    @Length(max = 1000, message = "图片长度不能超过1000")
    private String imgUrl;

    @ApiModelProperty("标题")
    @Length(max = 255, message = "标题长度不能超过255")
    private String title;

    @ApiModelProperty("内容")
    private String content;

    @ApiModelProperty("状态")
    @NotBlank(message = "状态不能为空")
    private String status;

    @ApiModelProperty("排序")
    private Integer sort;
}