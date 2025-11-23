package com.qianchao.admin.blindbox.param;

import com.qianchao.framework.web.param.PageParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import java.util.Date;

/**
 * @author qianchao
 * @date 2023-12-23
 */
@Data
@ApiModel("公共设置分页查询参数")
public class BlindSettingPageParam extends PageParam {

    @ApiModelProperty("标题")
    @Length(max = 191, message = "标题长度不能超过191")
    private String title;

    @ApiModelProperty("类型")
    private Long type;

    @ApiModelProperty("标识")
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
