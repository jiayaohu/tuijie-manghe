package com.qianchao.admin.blindbox.param;

import com.qianchao.framework.web.param.PageParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import java.util.Date;

/**
 * @author qianchao
 * @date 2024-02-23
 */
@Data
@ApiModel("抽奖图分页查询参数")
public class BlindLotteryImgPageParam extends PageParam {

    @ApiModelProperty("名称")
    @Length(max = 255, message = "名称长度不能超过255")
    private String name;

    @ApiModelProperty("图片")
    @Length(max = 255, message = "图片长度不能超过255")
    private String img;

    @ApiModelProperty("类型（0通用，1生日，2节日）")
    private Long type;

    @ApiModelProperty("状态（0正常。1禁用）")
    private Long status;

    @ApiModelProperty("创建时间")
    private Date createdAt;

    @ApiModelProperty("修改时间")
    private Date updatedAt;

}
