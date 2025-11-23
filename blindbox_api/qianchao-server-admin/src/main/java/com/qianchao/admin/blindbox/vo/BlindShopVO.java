package com.qianchao.admin.blindbox.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import java.util.Date;

/**
 * @author qianchao
 * @date 2023-12-18
 */
@Data
@ApiModel("商圈VO")
public class BlindShopVO {

    @ApiModelProperty("$column.columnComment")
    private Long id;

    @ApiModelProperty("名称")
    @Length(max = 255, message = "名称长度不能超过255")
    private String name;

    @ApiModelProperty("状态(0启用，1禁用)")
    private Long status;

    @ApiModelProperty("城市id")
    private String cityId;

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;

    @ApiModelProperty("省id")
    private String provinceId;

    @ApiModelProperty("区id")
    private String areaId;
}