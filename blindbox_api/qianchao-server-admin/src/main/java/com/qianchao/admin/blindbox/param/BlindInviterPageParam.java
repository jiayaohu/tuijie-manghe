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
@ApiModel("用户邀请分页查询参数")
public class BlindInviterPageParam extends PageParam {

    @ApiModelProperty("邀请人id")
    private Long userId;

    @ApiModelProperty("被邀请人id")
    private Long inviterUserId;

    @ApiModelProperty("推荐人是否为代理(0否，1是)")
    private Long recType;

}
