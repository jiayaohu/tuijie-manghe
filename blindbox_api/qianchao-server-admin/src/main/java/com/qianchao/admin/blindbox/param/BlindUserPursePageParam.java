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
@ApiModel("用户钱包分页查询参数")
public class BlindUserPursePageParam extends PageParam {

    @ApiModelProperty("可提现余额")
    private BigDecimal balance;

    @ApiModelProperty("总额")
    private BigDecimal amount;

    @ApiModelProperty("关联用户id")
    private Long userId;

    @ApiModelProperty("身份(0普通，1商家，2代理)")
    private Long type;

}
