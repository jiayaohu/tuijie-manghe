package com.qianchao.admin.blindbox.param;

import com.qianchao.framework.web.param.PageParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("提成金额记录分页查询参数")
public class BlindCommissionPageParam extends PageParam {

    @ApiModelProperty("关联用户id")
    private Long userId;

    @ApiModelProperty("类型（0发布盲盒，1盲盒结余，2兑换卡券，3提现）")
    private Long type;

    @ApiModelProperty("状态(0待审核，1通过，2拒绝）")
    private Long status;

    @ApiModelProperty("金额")
    private BigDecimal price;

    @ApiModelProperty("用户身份(0用户，1商家，2代理)")
    private Long userType;

}
