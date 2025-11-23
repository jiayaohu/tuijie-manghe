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
@ApiModel("城市VO")
public class BlindCityVO {

    @ApiModelProperty("$column.columnComment")
    private Integer id;

    @ApiModelProperty("$column.columnComment")
    private Integer parentId;

    @ApiModelProperty("$column.columnComment")
    @NotBlank(message = "${comment}不能为空")
    @Length(max = 10, message = "${comment}长度不能超过10")
    private String code;

    @ApiModelProperty("$column.columnComment")
    @NotBlank(message = "${comment}不能为空")
    @Length(max = 191, message = "${comment}长度不能超过191")
    private String name;

    @ApiModelProperty("$column.columnComment")
    private Date createdAt;

    @ApiModelProperty("$column.columnComment")
    private Date updatedAt;
}