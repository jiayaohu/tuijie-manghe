package com.qianchao.admin.blindbox.vo;

import com.qianchao.blindbox.domain.BlindCommission;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.hibernate.validator.constraints.Length;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("用户钱包VO")
public class BlindUserPurseVO {

    @ApiModelProperty("主键")
    private Long id;

    @ApiModelProperty("可提现余额")
    private BigDecimal balance;

    @ApiModelProperty("总额")
    private BigDecimal amount;

    @ApiModelProperty("关联用户id")
    private Long userId;

    @ApiModelProperty("身份(0普通，1商家，2代理)")
    private Long type;

    @ApiModelProperty("收益记录")
    private List<BlindCommission> commissionList;
}