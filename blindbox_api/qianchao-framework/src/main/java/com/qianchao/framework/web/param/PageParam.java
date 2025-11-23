package com.qianchao.framework.web.param;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@Data
public class PageParam {

    @NotNull(message = "页码不能为空")
    @Min(value = 1, message = "页码最小值为1")
    @ApiModelProperty(value = "页码", required = true, example = "1")
    private Long pageNum;

    @NotNull(message = "每页记录数不能为空")
    @Min(value = 1, message = "每页页记录数最小值为1")
    @ApiModelProperty(value = "每页页记录数", required = true, example = "10")
    private Long pageSize;

}
