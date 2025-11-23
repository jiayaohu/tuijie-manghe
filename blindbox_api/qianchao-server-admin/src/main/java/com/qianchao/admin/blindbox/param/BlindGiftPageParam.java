package com.qianchao.admin.blindbox.param;

import com.qianchao.framework.web.param.PageParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author qianchao
 * @date 2024-03-08
 */
@Data
@ApiModel("礼物分页查询参数")
public class BlindGiftPageParam extends PageParam {

    @ApiModelProperty("名称")
    @Length(max = 255, message = "名称长度不能超过255")
    private String name;

    @ApiModelProperty("封面")
    @Length(max = 500, message = "封面长度不能超过500")
    private String img;

    @ApiModelProperty("库存")
    private Integer inventory;

    @ApiModelProperty("金额")
    private BigDecimal price;

    @ApiModelProperty("状态（0正常，1下架）")
    private Long status;

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;

}
