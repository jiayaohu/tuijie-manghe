package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("用户钱包分页展示VO")
public class BlindUserPursePageVO {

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

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;
}