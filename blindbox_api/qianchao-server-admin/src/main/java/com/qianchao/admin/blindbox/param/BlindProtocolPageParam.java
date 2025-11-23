package com.qianchao.admin.blindbox.param;

import com.qianchao.framework.web.param.PageParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("协议分页查询参数")
public class BlindProtocolPageParam extends PageParam {

    @ApiModelProperty("标题")
    @Length(max = 50, message = "标题长度不能超过50")
    private String title;

    @ApiModelProperty("封面")
    @Length(max = 500, message = "封面长度不能超过500")
    private String image;

    @ApiModelProperty("状态 0-启用 1-禁用")
    private Long status;

}
