package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.hibernate.validator.constraints.Length;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("提成金额记录VO")
public class BlindCommissionVO {

    @ApiModelProperty(" ")
    private Long id;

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