package com.qianchao.admin.blindbox.param;

import com.qianchao.framework.web.param.PageParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("订单分页查询参数")
public class BlindOrderPageParam extends PageParam {

    @ApiModelProperty("城市id")
    private Integer cityId;

    @ApiModelProperty("商圈id")
    private Long releId;

    @ApiModelProperty("推荐人Id")
    private Long recId;

    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("商家id")
    private Long busId;

    @ApiModelProperty("关联卡券/盲盒id")
    private Long commId;

    @ApiModelProperty("购买/开盒时间")
    private Date payTime;

    @ApiModelProperty("$column.columnComment")
    private Long status;

    @ApiModelProperty("退卡时间")
    private Date refundTime;

}
