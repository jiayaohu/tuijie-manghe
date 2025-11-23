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
@ApiModel("转送记录分页查询参数")
public class BlindCommSendPageParam extends PageParam {

    @ApiModelProperty("转送用户")
    private Long sendUserId;

    @ApiModelProperty("接收用户")
    private Long recUserId;

    @ApiModelProperty("物品id")
    private Long releId;

    @ApiModelProperty("状态（0待接收，1已接收）")
    private Long status;

}
