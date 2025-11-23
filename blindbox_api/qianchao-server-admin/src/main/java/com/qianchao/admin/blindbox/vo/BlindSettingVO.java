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
 * @date 2023-12-23
 */
@Data
@ApiModel("公共设置VO")
public class BlindSettingVO {

    @ApiModelProperty("$column.columnComment")
    private String id;

    @ApiModelProperty("标题")
    @NotBlank(message = "标题不能为空")
    @Length(max = 191, message = "标题长度不能超过191")
    private String title;

    @ApiModelProperty("类型")
    private Long type;

    @ApiModelProperty("标识")
    @NotBlank(message = "标识不能为空")
    @Length(max = 191, message = "标识长度不能超过191")
    private String alias;

    @ApiModelProperty("值")
    private String value;

    @ApiModelProperty("$column.columnComment")
    private Date createdAt;

    @ApiModelProperty("$column.columnComment")
    private Date updatedAt;

    @ApiModelProperty("$column.columnComment")
    private Date deletedAt;
}