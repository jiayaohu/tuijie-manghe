package com.qianchao.admin.blindbox.param;

import com.qianchao.framework.web.param.PageParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import java.util.Date;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("城市分页查询参数")
public class BlindCityPageParam extends PageParam {

    @ApiModelProperty("$column.columnComment")
    private Integer parentId;

    @ApiModelProperty("$column.columnComment")
    @Length(max = 10, message = "${comment}长度不能超过10")
    private String code;

    @ApiModelProperty("$column.columnComment")
    @Length(max = 191, message = "${comment}长度不能超过191")
    private String name;

    @ApiModelProperty("$column.columnComment")
    private Date createdAt;

    @ApiModelProperty("$column.columnComment")
    private Date updatedAt;

}
