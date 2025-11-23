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
@ApiModel("邀请海报分页查询参数")
public class BlindPostersPageParam extends PageParam {

    @ApiModelProperty("图片")
    @Length(max = 1000, message = "图片长度不能超过1000")
    private String imgUrl;

    @ApiModelProperty("状态")
    private Long status;

    @ApiModelProperty("排序")
    private Integer sort;

}
