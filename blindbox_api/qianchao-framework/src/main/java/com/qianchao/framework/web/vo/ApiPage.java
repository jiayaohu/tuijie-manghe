package com.qianchao.framework.web.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "分页结果", description = "分页结果")
public class ApiPage<T> implements Serializable {
    private static final long serialVersionUID = 1L;
    @ApiModelProperty("分页记录")
    private List<T> rows;
    @ApiModelProperty("总记录数")
    private long total;
}
