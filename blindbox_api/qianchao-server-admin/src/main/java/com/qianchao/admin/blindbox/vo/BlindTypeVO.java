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
@ApiModel("分类VO")
public class BlindTypeVO {

    @ApiModelProperty("$column.columnComment")
    private Long id;

    @ApiModelProperty("名称")
    @Length(max = 255, message = "名称长度不能超过255")
    private String name;

    @ApiModelProperty("状态（0正常，1停用）")
    private Long status;
}