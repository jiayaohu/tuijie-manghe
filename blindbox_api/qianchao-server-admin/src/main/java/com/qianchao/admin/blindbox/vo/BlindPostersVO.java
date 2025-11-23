package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.hibernate.validator.constraints.Length;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("邀请海报VO")
public class BlindPostersVO {

    @ApiModelProperty("ID")
    private Long id;

    @ApiModelProperty("图片")
    @NotBlank(message = "图片不能为空")
    @Length(max = 1000, message = "图片长度不能超过1000")
    private String imgUrl;

    @ApiModelProperty("状态")
    private Long status;

    @ApiModelProperty("排序")
    private Integer sort;
}