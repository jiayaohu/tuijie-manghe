package com.qianchao.admin.blindbox.param;

import com.qianchao.framework.web.param.PageParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("收藏分页查询参数")
public class BlindCollectPageParam extends PageParam {

    @ApiModelProperty("关联商家id")
    private Long releId;

    @ApiModelProperty("状态 0-收藏 1-取消")
    private Long status;

    @ApiModelProperty("关联用户id")
    private Long userId;

}
