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
@ApiModel("分类分页查询参数")
public class BlindTypePageParam extends PageParam {

    @ApiModelProperty("名称")
    @Length(max = 255, message = "名称长度不能超过255")
    private String name;

    @ApiModelProperty("状态（0正常，1停用）")
    private Long status;

}
